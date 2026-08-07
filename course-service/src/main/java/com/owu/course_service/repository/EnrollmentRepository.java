package com.owu.course_service.repository;
import com.owu.course_service.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; import java.util.Optional;
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long>{List<Enrollment> findByStudentEmailIgnoreCase(String email); default List<Enrollment> findByStudentEmail(String email){return findByStudentEmailIgnoreCase(email);} List<Enrollment> findByCourseId(Long courseId); Optional<Enrollment> findByStudentEmailIgnoreCaseAndCourseId(String email,Long courseId);}
