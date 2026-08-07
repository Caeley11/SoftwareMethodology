package com.owu.course_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "modules")
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int moduleOrder; // e.g., 1, 2, 3 so they display in the correct order

    // Links this module to a specific course
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    public Module() {}

    public Module(String title, int moduleOrder, Course course) {
        this.title = title;
        this.moduleOrder = moduleOrder;
        this.course = course;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getModuleOrder() { return moduleOrder; }
    public void setModuleOrder(int moduleOrder) { this.moduleOrder = moduleOrder; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}