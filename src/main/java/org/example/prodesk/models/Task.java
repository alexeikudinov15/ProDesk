package org.example.prodesk.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task {
    private Integer id;
    private Integer projectId;
    private Integer executorId;
    private Integer creatorId;
    private Integer statusId;
    private Integer priorityId;
    private String title;
    private String description;
    private LocalDate dueDate;
    private LocalDateTime createdAt;

    public Task(){
    }

    public Task(Integer id, Integer projectId, Integer executorId, Integer creatorId, Integer statusId, Integer priorityId, String title, String description, LocalDate dueDate, LocalDateTime createdAt) {
        this.id = id;
        this.projectId = projectId;
        this.executorId = executorId;
        this.creatorId = creatorId;
        this.statusId = statusId;
        this.priorityId = priorityId;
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

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getExecutorId() {
        return executorId;
    }

    public void setExecutorId(Integer executorId) {
        this.executorId = executorId;
    }

    public Integer getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Integer creatorId) {
        this.creatorId = creatorId;
    }

    public Integer getStatusId() {
        return statusId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public Integer getPriorityId() {
        return priorityId;
    }

    public void setPriorityId(Integer priorityId) {
        this.priorityId = priorityId;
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
}
