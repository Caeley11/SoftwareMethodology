package com.owu.course_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "lessons")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int lessonOrder;

    // Links this lesson directly to a specific module
    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module module;

    public Lesson() {}

    public Lesson(String title, int lessonOrder, Module module) {
        this.title = title;
        this.lessonOrder = lessonOrder;
        this.module = module;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getLessonOrder() { return lessonOrder; }
    public void setLessonOrder(int lessonOrder) { this.lessonOrder = lessonOrder; }

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }
}