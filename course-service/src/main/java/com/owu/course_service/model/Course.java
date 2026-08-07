package com.owu.course_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String title;
    @Column(length = 2000) private String description;
    private String category;
    private String instructorName;
    private String instructorEmail;
    private String status;
    private String courseCode;
    private String semester;
    private String academicYear;
    private String startDate;
    private String endDate;
    private String availability;
    private Integer maxStudents;
    @Column(length = 2000) private String prerequisites;
    private String syllabusFileName;
    private String imageFileName;
    private LocalDateTime createdAt;

    public Course() {}
    public Course(String title, String description, String category, String instructorName, String instructorEmail) {
        this.title=title; this.description=description; this.category=category; this.instructorName=instructorName; this.instructorEmail=instructorEmail;
    }
    @PrePersist void prePersist(){ if(status==null||status.isBlank()) status="PUBLISHED"; createdAt=LocalDateTime.now(); }
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public String getInstructorName(){return instructorName;} public void setInstructorName(String instructorName){this.instructorName=instructorName;}
    public String getInstructorEmail(){return instructorEmail;} public void setInstructorEmail(String instructorEmail){this.instructorEmail=instructorEmail;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public String getCourseCode(){return courseCode;} public void setCourseCode(String courseCode){this.courseCode=courseCode;}
    public String getSemester(){return semester;} public void setSemester(String semester){this.semester=semester;}
    public String getAcademicYear(){return academicYear;} public void setAcademicYear(String academicYear){this.academicYear=academicYear;}
    public String getStartDate(){return startDate;} public void setStartDate(String startDate){this.startDate=startDate;}
    public String getEndDate(){return endDate;} public void setEndDate(String endDate){this.endDate=endDate;}
    public String getAvailability(){return availability;} public void setAvailability(String availability){this.availability=availability;}
    public Integer getMaxStudents(){return maxStudents;} public void setMaxStudents(Integer maxStudents){this.maxStudents=maxStudents;}
    public String getPrerequisites(){return prerequisites;} public void setPrerequisites(String prerequisites){this.prerequisites=prerequisites;}
    public String getSyllabusFileName(){return syllabusFileName;} public void setSyllabusFileName(String syllabusFileName){this.syllabusFileName=syllabusFileName;}
    public String getImageFileName(){return imageFileName;} public void setImageFileName(String imageFileName){this.imageFileName=imageFileName;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
}
