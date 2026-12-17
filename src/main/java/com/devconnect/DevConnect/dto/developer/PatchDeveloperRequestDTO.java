package com.devconnect.DevConnect.dto.developer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * PATCH contract: omitted fields remain unchanged. Explicit null is rejected
 * for
 * required scalar fields, clears githubUrl/linkedinUrl, and clears skills for
 * null.
 */
public class PatchDeveloperRequestDTO {
    @Size(min = 2, max = 100)
    private String name;
    @Email
    @Size(max = 255)
    private String email;
    @Pattern(regexp = "^\\+[1-9]\\d{6,14}$")
    private String phoneNumber;
    @Size(max = 2000)
    private String bio;
    @URL
    private String githubUrl;
    @URL
    private String linkedInUrl;
    @Min(0)
    @Max(60)
    private Double yearsOfExperience;
    private List<String> skills;

    @JsonIgnore
    private final Set<String> presentFields = new HashSet<>();

    public String getName() {
        return name;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setName(String name) {
        this.name = name;
        presentFields.add("name");
    }

    public String getEmail() {
        return email;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setEmail(String email) {
        this.email = email;
        presentFields.add("email");
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        presentFields.add("phoneNumber");
    }

    public String getBio() {
        return bio;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setBio(String bio) {
        this.bio = bio;
        presentFields.add("bio");
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
        presentFields.add("githubUrl");
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setLinkedInUrl(String linkedInUrl) {
        this.linkedInUrl = linkedInUrl;
        presentFields.add("linkedInUrl");
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
        presentFields.add("yearsOfExperience");
    }

    public List<String> getSkills() {
        return skills;
    }

    @JsonSetter(nulls = Nulls.SET)
    public void setSkills(List<String> skills) {
        this.skills = skills;
        presentFields.add("skills");
    }

    @JsonIgnore
    public boolean isPresent(String field) {
        return presentFields.contains(field);
    }
}
