package com.owu.course_service.event;
import com.fasterxml.jackson.core.JsonProcessingException; import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate; import org.springframework.stereotype.Component;
import java.time.Instant; import java.util.LinkedHashMap; import java.util.Map;
@Component
public class CourseEventPublisher{
 private final KafkaTemplate<String,String> kafka; private final ObjectMapper mapper;
 public CourseEventPublisher(KafkaTemplate<String,String> kafka,ObjectMapper mapper){this.kafka=kafka;this.mapper=mapper;}
 public void studentEnrolled(Long enrollmentId,String email,Long courseId,String courseTitle){publish("student-enrolled",email,Map.of("eventType","StudentEnrolled","enrollmentId",enrollmentId,"studentEmail",email,"courseId",courseId,"courseTitle",courseTitle));}
 public void materialUploaded(Long materialId,Long courseId,String courseTitle,String fileName){publish("material-uploaded",String.valueOf(courseId),Map.of("eventType","MaterialUploaded","materialId",materialId,"courseId",courseId,"courseTitle",courseTitle,"fileName",fileName));}
 private void publish(String topic,String key,Map<String,Object> data){Map<String,Object> event=new LinkedHashMap<>(data);event.put("occurredAt",Instant.now().toString());try{kafka.send(topic,key,mapper.writeValueAsString(event));}catch(JsonProcessingException e){throw new IllegalStateException("Cannot serialize event",e);}}
}
