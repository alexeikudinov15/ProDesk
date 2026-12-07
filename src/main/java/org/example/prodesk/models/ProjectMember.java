package org.example.prodesk.models;

public class ProjectMember {
    private Integer userId;
    private Integer projectId;
    private Integer projectRoleId;

    public ProjectMember() {
    }

    public ProjectMember(Integer userId, Integer projectId, Integer projectRoleId) {
        this.userId = userId;
        this.projectId = projectId;
        this.projectRoleId = projectRoleId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getProjectRoleId() {
        return projectRoleId;
    }

    public void setProjectRoleId(Integer projectRoleId) {
        this.projectRoleId = projectRoleId;
    }
}
