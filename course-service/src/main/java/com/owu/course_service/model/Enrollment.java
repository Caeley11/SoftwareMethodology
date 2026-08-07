package com.owu.course_service.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="enrollments", uniqueConstraints=@UniqueConstraint(columnNames={"student_email","course_id"}))
public class Enrollment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="student_email",nullable=false) private String studentEmail;
    @ManyToOne(optional=false) @JoinColumn(name="course_id") @JsonIgnoreProperties({"hibernateLazyInitializer","handler"}) private Course course;
    private int progressPercentage;
    private String status;
    private LocalDateTime enrolledAt;
    public Enrollment(){}
    public Enrollment(String studentEmail,Course course,int progressPercentage,String status){this.studentEmail=studentEmail;this.course=course;this.progressPercentage=progressPercentage;this.status=status;}
    @PrePersist void prePersist(){enrolledAt=LocalDateTime.now();if(status==null)status="In Progress";}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getStudentEmail(){return studentEmail;} public void setStudentEmail(String studentEmail){this.studentEmail=studentEmail;}
    public Course getCourse(){return course;} public void setCourse(Course course){this.course=course;}
    public int getProgressPercentage(){return progressPercentage;} public void setProgressPercentage(int progressPercentage){this.progressPercentage=progressPercentage;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public LocalDateTime getEnrolledAt(){return enrolledAt;} public void setEnrolledAt(LocalDateTime enrolledAt){this.enrolledAt=enrolledAt;}
}
