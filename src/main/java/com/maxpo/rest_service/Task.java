package com.maxpo.rest_service;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "title must not be blank")
    @Size(max = 100, message = "title must be at most 100 characters")
    @Column(nullable = false, length = 100)
    private String title;

    @Size(max = 1000, message = "description must be at most 1000 characters")
    @Column(length = 1000)
    private String description;

    @NotBlank(message = "status must not be blank")
    @Pattern(regexp = "todo|in_progress|done", message = "status must be todo, in_progress or done")
    @Column(nullable = false)
    private String status;

    public Task() {
    }

    public Task(String title, String description, String status) {
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
