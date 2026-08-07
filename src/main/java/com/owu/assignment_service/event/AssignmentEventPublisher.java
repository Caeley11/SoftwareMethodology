package com.owu.assignment_service.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class AssignmentEventPublisher {
    private final KafkaTemplate<String, String> kafka;
    private final ObjectMapper mapper;

    public AssignmentEventPublisher(KafkaTemplate<String, String> kafka, ObjectMapper mapper) {
        this.kafka = kafka;
        this.mapper = mapper;
    }

    public void created(Long id, Long courseId, String title) {
        publish(
                "assignment-created",
                String.valueOf(courseId),
                Map.of(
                        "eventType", "AssignmentCreated",
                        "assignmentId", id,
                        "courseId", courseId,
                        "title", title
                )
        );
    }

    public void submitted(
            Long submissionId,
            Long assignmentId,
            Long courseId,
            String assignmentTitle,
            String studentEmail,
            String instructorEmail,
            Integer attempt
    ) {
        Map<String, Object> event = new LinkedHashMap<>();
        event.put("eventType", "AssignmentSubmitted");
        event.put("submissionId", submissionId);
        event.put("assignmentId", assignmentId);
        event.put("courseId", courseId);
        event.put("assignmentTitle", assignmentTitle);
        event.put("studentEmail", studentEmail);
        event.put("instructorEmail", instructorEmail);
        event.put("attemptNumber", attempt);
        publish("assignment-submitted", studentEmail, event);
    }

    public void graded(Long submissionId, Long assignmentId, String email, Integer score) {
        publish(
                "grade-released",
                email,
                Map.of(
                        "eventType", "GradeReleased",
                        "submissionId", submissionId,
                        "assignmentId", assignmentId,
                        "studentEmail", email,
                        "score", score
                )
        );
    }

    private void publish(String topic, String key, Map<String, Object> data) {
        Map<String, Object> event = new LinkedHashMap<>(data);
        event.put("occurredAt", Instant.now().toString());
        try {
            kafka.send(topic, key, mapper.writeValueAsString(event));
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Unable to serialize assignment event", exception);
        }
    }
}
