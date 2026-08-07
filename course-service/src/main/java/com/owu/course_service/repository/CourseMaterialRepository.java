package com.owu.course_service.repository;
import com.owu.course_service.model.CourseMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CourseMaterialRepository extends JpaRepository<CourseMaterial,Long>{List<CourseMaterial> findByCourseIdOrderByUploadedAtDesc(Long courseId); default List<CourseMaterial> findByCourseId(Long id){return findByCourseIdOrderByUploadedAtDesc(id);}}
