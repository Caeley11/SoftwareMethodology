package com.owu.course_service.repository;
import com.owu.course_service.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CourseRepository extends JpaRepository<Course,Long>{List<Course> findByInstructorEmailIgnoreCase(String instructorEmail); default List<Course> findByInstructorEmail(String email){return findByInstructorEmailIgnoreCase(email);} List<Course> findByStatusIgnoreCase(String status);}
