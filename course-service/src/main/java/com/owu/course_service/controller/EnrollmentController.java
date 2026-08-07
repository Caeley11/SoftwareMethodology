package com.owu.course_service.controller;
import com.owu.course_service.model.Enrollment; import com.owu.course_service.service.EnrollmentService; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@CrossOrigin(origins="*") @RestController @RequestMapping("/api/enrollments")
public class EnrollmentController{
 private final EnrollmentService service; public EnrollmentController(EnrollmentService service){this.service=service;}
 @PostMapping("/enroll") public ResponseEntity<Enrollment> enroll(@RequestBody Map<String,String> p){return ResponseEntity.status(HttpStatus.CREATED).body(service.enrollStudent(p.get("email"),Long.valueOf(p.get("courseId"))));}
 @GetMapping("/my-courses") public List<Enrollment> mine(@RequestParam String email){return service.getStudentEnrollments(email);} @GetMapping("/student/{email}") public List<Enrollment> byStudent(@PathVariable String email){return service.getStudentEnrollments(email);} @GetMapping("/course/{courseId}") public List<Enrollment> byCourse(@PathVariable Long courseId){return service.getCourseEnrollments(courseId);}
 @DeleteMapping("/unenroll") public ResponseEntity<Map<String,String>> unenroll(@RequestBody Map<String,String> p){service.unenrollStudent(p.get("email"),Long.valueOf(p.get("courseId")));return ResponseEntity.ok(Map.of("message","Successfully unenrolled"));}
 @PatchMapping("/progress") public Enrollment progress(@RequestBody Map<String,String> p){return service.updateProgress(p.get("email"),Long.valueOf(p.get("courseId")),Integer.parseInt(p.get("progress")));}
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> bad(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}
}
