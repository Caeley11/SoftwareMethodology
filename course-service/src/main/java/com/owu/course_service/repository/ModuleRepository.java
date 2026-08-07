package com.owu.course_service.repository;

import com.owu.course_service.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ModuleRepository extends JpaRepository<Module, Long> {
    // Fetches modules for a course and sorts them by their moduleOrder number
    List<Module> findByCourseIdOrderByModuleOrderAsc(Long courseId);
}