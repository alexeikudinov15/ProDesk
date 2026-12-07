package org.example.prodesk.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Project {
    private Integer id;
    private Integer statusId;
    private String title;
    private String description;
    private LocalDate dueDate;
    private LocalDateTime createdAt;

    private static Project currentProject;

    public Project() {
    }

    public Project(Integer id, Integer statusId, String title, String description, LocalDate dueDate, LocalDateTime createdAt) {
        this.id = id;
        this.statusId = statusId;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getStatusId() {
        return statusId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static Project getCurrentProject() {
        return currentProject;
    }

    public static void setCurrentProject(Project currentProject) {
        Project.currentProject = currentProject;
    }
}
