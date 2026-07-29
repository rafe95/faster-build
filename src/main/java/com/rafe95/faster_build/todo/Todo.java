package com.rafe95.faster_build.todo;

import java.time.LocalDate;

public class Todo {
    private Long id;
    private String taskName;
    private boolean completed;
    private String assignee;
    private LocalDate dueDate;
    private LocalDate createdAt;

    public Todo() {}

    public Todo(Long id, String taskName, boolean completed, String assignee, LocalDate dueDate, LocalDate createdAt) {
        this.id = id;
        this.taskName = taskName;
        this.completed = completed;
        this.assignee = assignee;
        this.dueDate = dueDate;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }
}
