package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
    }

    @Override
    public List<Project> getProjectsBySkill(String skill) {
        return projectRepository.findByTechStackNameIgnoreCase(skill);
    }

    @Override
    public List<Project> getProjectsByDeveloperId(Long id) {
        return projectRepository.findByDeveloperId(id);
    }

    @Override
    public Project createProject(Project project) {
        if (project == null || project.getProjectTitle() == null
                || project.getDescription() == null || project.getOwner() == null) {
            return null;
        }
        project.setProjectId(null);
        return projectRepository.save(project);
    }

    @Override
    public Project replaceProject(Long id, Project project) {
        Project existing = projectRepository.findById(id).orElse(null);
        if (existing == null || project == null) {
            return null;
        }

        existing.setProjectTitle(project.getProjectTitle());
        existing.setDescription(project.getDescription());
        existing.setGithubUrl(project.getGithubUrl());
        existing.setOwner(project.getOwner());
        existing.setTechStack(project.getTechStack());
        return projectRepository.save(existing);
    }

    @Override
    public Project updateProject(Long id, Map<String, Object> updatedValues) {
        Project existing = projectRepository.findById(id).orElse(null);
        if (existing == null || updatedValues == null) {
            return null;
        }

        if (updatedValues.containsKey("projectTitle") && updatedValues.get("projectTitle") != null) {
            existing.setProjectTitle(updatedValues.get("projectTitle").toString());
        }
        if (updatedValues.containsKey("description") && updatedValues.get("description") != null) {
            existing.setDescription(updatedValues.get("description").toString());
        }
        if (updatedValues.containsKey("githubUrl")) {
            existing.setGithubUrl(updatedValues.get("githubUrl") == null
                    ? null
                    : updatedValues.get("githubUrl").toString());
        }
        return projectRepository.save(existing);
    }
}
