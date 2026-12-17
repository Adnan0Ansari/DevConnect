package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.Project;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class ProjectResponseDTO {
    private Long id;
    private String projectTitle;
    private String description;
    private Long ownerId;
    private String ownerName;
    private String githubUrl;
    private List<String> techStack;
    private LocalDateTime createdAt;

    public static ProjectResponseDTO from(Project project) {
        ProjectResponseDTO response = new ProjectResponseDTO();
        response.id = project.getProjectId();
        response.projectTitle = project.getProjectTitle();
        response.description = project.getDescription();
        if (project.getOwner() != null) {
            response.ownerId = project.getOwner().getDeveloperId();
            response.ownerName = project.getOwner().getName();
        }
        response.githubUrl = project.getGithubUrl();
        response.techStack = project.getTechStack() == null ? List.of()
                : project.getTechStack().stream().map(skill -> skill.getName()).collect(Collectors.toList());
        response.createdAt = project.getCreatedAt();
        return response;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public void setTechStack(List<String> techStack) {
        this.techStack = techStack;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
