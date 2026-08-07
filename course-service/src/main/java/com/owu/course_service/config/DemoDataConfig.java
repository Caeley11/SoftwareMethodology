package com.owu.course_service.config;
import com.owu.course_service.model.Course; import com.owu.course_service.repository.CourseRepository; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.*;
@Configuration public class DemoDataConfig{@Bean CommandLineRunner seedCourses(CourseRepository r){return args->{if(r.count()>0)return;Course c=new Course("Web Application Development","Learn modern web development fundamentals.","Computer Science","Sarah Mitchell","instructor@sepnp.local");c.setStatus("PUBLISHED");r.save(c);};}}
