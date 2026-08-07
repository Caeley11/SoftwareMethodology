package com.owu.course_service;

import com.owu.course_service.model.Course;
import com.owu.course_service.model.CourseMaterial;
import com.owu.course_service.model.Lesson;
import com.owu.course_service.model.Module;
import com.owu.course_service.model.Enrollment; // <-- NEW
import com.owu.course_service.repository.CourseRepository;
import com.owu.course_service.repository.CourseMaterialRepository;
import com.owu.course_service.repository.LessonRepository;
import com.owu.course_service.repository.ModuleRepository;
import com.owu.course_service.repository.EnrollmentRepository; // <-- NEW
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CourseServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CourseServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner loadInitialCourseData(
            CourseRepository courseRepository,
            ModuleRepository moduleRepository,
            LessonRepository lessonRepository,
            CourseMaterialRepository materialRepository,
            EnrollmentRepository enrollmentRepository) { // <-- INJECTED HERE
        return args -> {
            if (courseRepository.count() == 0) {
                // 1. Create the Courses (Emails match the User Service exactly)
                Course course1 = new Course("Introduction to Web Development", "HTML, CSS, JavaScript fundamentals for beginner developers.", "cs", "Dr. Emma Wilson", "emma.wilson@university.edu");
                Course course2 = new Course("College Calculus I", "Limits, derivatives, and integral applications for undergraduates.", "math", "Prof. Mark Stevens", "mark.stevens@university.edu");
                Course course3 = new Course("General Organic Chemistry", "Molecular structures, bonding, and core organic reactions.", "chem", "Dr. Lisa Chen", "lisa.chen@university.edu");

                courseRepository.save(course1);
                courseRepository.save(course2);
                courseRepository.save(course3);

                // 2. Create Curriculum Modules for Course 1 (Web Dev)
                Module mod1 = new Module("Module 1: HTML Fundamentals", 1, course1);
                Module mod2 = new Module("Module 2: CSS Layout & Styling", 2, course1);
                moduleRepository.save(mod1);
                moduleRepository.save(mod2);

                // 3. Create Lessons for the Modules
                lessonRepository.save(new Lesson("Lesson 1: Document Structure & Basic Tags", 1, mod1));
                lessonRepository.save(new Lesson("Lesson 2: Semantic Header, Section & Footer", 2, mod1));
                lessonRepository.save(new Lesson("Lesson 1: Selectors, Colors & Typography", 1, mod2));

                // 4. Create Downloadable Materials for Course 1
                materialRepository.save(new CourseMaterial("HTML Fundamentals Reading", "HTML_Fundamentals_Reading.pdf", "pdf", "1.2 MB", course1));
                materialRepository.save(new CourseMaterial("CSS Layout & Flexbox Lecture Slides", "CSS_Layout_Slides.pptx", "slide", "3.8 MB", course1));
                materialRepository.save(new CourseMaterial("HTML Basics Recorded Lecture", "HTML_Basics_Lecture.mp4", "video", "28 Min", course1));

                // 5. ENROLL ALICE IN ALL 3 COURSES
                enrollmentRepository.save(new Enrollment("alice@student.edu", course1, 65, "In Progress"));
                enrollmentRepository.save(new Enrollment("alice@student.edu", course2, 42, "In Progress"));
                enrollmentRepository.save(new Enrollment("alice@student.edu", course3, 100, "Completed"));

                System.out.println("✅ Complex Course Data AND Enrollments fully loaded into H2!");
            }
        };
    }
}