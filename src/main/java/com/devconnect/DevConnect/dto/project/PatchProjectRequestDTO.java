package com.devconnect.DevConnect.dto.project;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * PATCH contract: omitted fields remain unchanged. Explicit null is rejected
 * for
 * projectTitle, description, and ownerId; it clears githubUrl or techStack.
 */
public class PatchProjectRequestDTO {
    @Size(min = 1, max = 255)
    private String projectTitle;
    @Size(min = 1, max = 2000)
    private String description;
    private Long ownerId;
    @URL
    private String githubUrl;
    private List<String> techStack;

    @JsonIgnore
    private final Set<String> presentFields = new HashSet<>();

    public String getProjectTitle() {
        return projectTitle;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
        presentFields.add("projectTitle");
    }

    public String getDescription() {
        return description;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setDescription(String description) {
        this.description = description;
        presentFields.add("description");
    }

    public Long getOwnerId() {
        return ownerId;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        presentFields.add("ownerId");
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
        presentFields.add("githubUrl");
    }

    public List<String> getTechStack() {
        return techStack;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setTechStack(List<String> techStack) {
        this.techStack = techStack;
        presentFields.add("techStack");
    }

    @JsonIgnore
    public boolean isPresent(String field) {
        return presentFields.contains(field);
    }
}
