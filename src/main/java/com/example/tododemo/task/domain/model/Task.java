package com.example.tododemo.task.domain.model;

import com.example.tododemo.task.domain.enums.TaskStatus;

import java.time.LocalDateTime;

public class Task {
    private Long id;
    private String title;
    private String description;


    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public Task(Long id, String title, String description,
                TaskStatus status, LocalDateTime createdAt,
                LocalDateTime updatedAt) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void complete() {
        if (this.status == TaskStatus.COMPLETED) {
            throw new IllegalStateException("Task is already completed");
        }

        if (this.status == TaskStatus.CANCELLED) {
            throw new IllegalStateException("Cancelled task cannot be completed");
        }

        this.status = TaskStatus.COMPLETED;
        this.updatedAt = LocalDateTime.now();
    }
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
