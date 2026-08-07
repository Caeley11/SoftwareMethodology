package com.owu.course_service.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "course_materials")
public class CourseMaterial {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String fileName;
    private String fileType;
    private String fileSize;
    private String fileUrl;
    @Column(length = 1500) private String description;
    private String weekLabel;
    private String visibility;
    private String publishDate;
    private LocalDateTime uploadedAt;
    @ManyToOne(optional=false) @JoinColumn(name="course_id") @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Course course;
    public CourseMaterial(){}
    public CourseMaterial(String title,String fileName,String fileType,String fileSize,Course course){this.title=title;this.fileName=fileName;this.fileType=fileType;this.fileSize=fileSize;this.course=course;}
    @PrePersist void prePersist(){uploadedAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getFileName(){return fileName;} public void setFileName(String fileName){this.fileName=fileName;}
    public String getFileType(){return fileType;} public void setFileType(String fileType){this.fileType=fileType;}
    public String getFileSize(){return fileSize;} public void setFileSize(String fileSize){this.fileSize=fileSize;}
    public String getFileUrl(){return fileUrl;} public void setFileUrl(String fileUrl){this.fileUrl=fileUrl;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public String getWeekLabel(){return weekLabel;} public void setWeekLabel(String weekLabel){this.weekLabel=weekLabel;}
    public String getVisibility(){return visibility;} public void setVisibility(String visibility){this.visibility=visibility;}
    public String getPublishDate(){return publishDate;} public void setPublishDate(String publishDate){this.publishDate=publishDate;}
    public LocalDateTime getUploadedAt(){return uploadedAt;} public void setUploadedAt(LocalDateTime uploadedAt){this.uploadedAt=uploadedAt;}
    public Course getCourse(){return course;} public void setCourse(Course course){this.course=course;}
}
