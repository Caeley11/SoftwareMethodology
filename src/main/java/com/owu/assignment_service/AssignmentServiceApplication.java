package com.owu.assignment_service;

import com.owu.assignment_service.model.Assignment;
import com.owu.assignment_service.repository.AssignmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AssignmentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AssignmentServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadAssignmentData(AssignmentRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                
                String htmlInstructions = "<p>Welcome to your first major project for the Introduction to Web Development course. For this assignment, you will build a personal portfolio website using basic HTML tags. You must demonstrate your understanding of semantic structure, media elements, and hyperlinks.</p><p class='font-bold text-darkGray mt-4'>Required Components:</p><ol class='list-decimal pl-5 space-y-2 mt-2'><li>A complete standard HTML5 document structure.</li><li>A functional navigation menu linking to at least three different sections.</li><li>At least one image element with appropriate alternative text.</li><li>Proper utilization of heading tags.</li></ol><p class='mt-4'>Ensure your file is compressed into a standard ZIP archive before uploading.</p>";

                repository.save(new Assignment(1L, "Introduction to Web Development", "HTML Project Submission", "Build a personal portfolio website using basic HTML tags.", htmlInstructions, "2026-06-28"));
                repository.save(new Assignment(1L, "Introduction to Web Development", "CSS Mini Layout Exercise", "Apply Flexbox and Grid to style a basic webpage.", "<p>Complete the CSS layout exercise provided in the repository.</p>", "2026-06-20"));
                repository.save(new Assignment(2L, "College Calculus I", "Derivatives Worksheet", "Solve derivative problems 1-20 from chapter 4.", "<p>Solve all problems showing full working steps. Submit as a scanned PDF.</p>", "2026-07-02"));
                repository.save(new Assignment(2L, "College Calculus I", "Limits Practice Homework", "Complete the limits worksheet provided in the course materials.", "<p>Complete all limit calculations on page 42.</p>", "2026-06-10"));
                repository.save(new Assignment(3L, "General Organic Chemistry", "Chapter 3 Molecular Quiz", "Online quiz covering molecular structures and basic bonding.", "<p>Complete the multiple choice quiz via the external testing portal.</p>", "2026-06-15"));
                
                System.out.println("Assignment database seeded with courses matching Course Service.");
            }
        };
    }
}