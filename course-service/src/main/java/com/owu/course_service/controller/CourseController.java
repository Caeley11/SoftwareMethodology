package com.owu.course_service.controller;
import com.owu.course_service.dto.MaterialRequest; import com.owu.course_service.model.Course; import com.owu.course_service.model.CourseMaterial; import com.owu.course_service.model.Module; import com.owu.course_service.model.Lesson; import com.owu.course_service.service.CourseService; import jakarta.validation.Valid;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@CrossOrigin(origins="*") @RestController @RequestMapping("/api/courses")
public class CourseController{
 private final CourseService service; public CourseController(CourseService service){this.service=service;}
 @PostMapping("/create") public ResponseEntity<Course> create(@Valid @RequestBody Course c){return ResponseEntity.status(HttpStatus.CREATED).body(service.createCourse(c));}
 @GetMapping("/all") public List<Course> all(@RequestParam(defaultValue="false") boolean publishedOnly){return publishedOnly?service.getPublishedCourses():service.getAllCourses();}
 @GetMapping("/instructor/{email}") public List<Course> instructor(@PathVariable String email){return service.getCoursesByInstructor(email);}
 @GetMapping("/{id}") public Course get(@PathVariable Long id){return service.getCourse(id);} @PutMapping("/{id}") public Course update(@PathVariable Long id,@RequestBody Course c){return service.updateCourse(id,c);} @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.deleteCourse(id);return ResponseEntity.noContent().build();}
 @GetMapping("/{id}/materials") public List<CourseMaterial> materials(@PathVariable Long id){return service.getMaterials(id);} @PostMapping("/{id}/materials") public ResponseEntity<CourseMaterial> addMaterial(@PathVariable Long id,@RequestBody MaterialRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.addMaterial(id,r));}
 @PutMapping("/materials/{id}") public CourseMaterial updateMaterial(@PathVariable Long id,@RequestBody MaterialRequest r){return service.updateMaterial(id,r);} @DeleteMapping("/materials/{id}") public ResponseEntity<Void> deleteMaterial(@PathVariable Long id){service.deleteMaterial(id);return ResponseEntity.noContent().build();}
 @GetMapping("/{id}/modules") public List<Module> modules(@PathVariable Long id){return service.getModules(id);} @PostMapping("/{id}/modules") public Module addModule(@PathVariable Long id,@RequestBody Module m){return service.addModule(id,m);} @PostMapping("/modules/{moduleId}/lessons") public Lesson addLesson(@PathVariable Long moduleId,@RequestBody Lesson l){return service.addLesson(moduleId,l);}
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP","service","course-service");}
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> bad(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}
}
