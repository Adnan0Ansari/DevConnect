package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this(projectRepository, null, null);
    }

    @Autowired
    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository,
            SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    public ProjectResponseDTO getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
        return ProjectResponseDTO.from(project);
    }

    @Override
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findByTechStackNameIgnoreCase(skill).stream()
                .map(ProjectResponseDTO::from).toList();
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id) {
        return projectRepository.findByDeveloperId(id).stream()
                .map(ProjectResponseDTO::from).toList();
    }

    @Override
    public ProjectResponseDTO createProject(CreateProjectRequestDTO request) {
        Developer owner = resolveOwner(request.getOwnerId());
        if (owner == null)
            return null;

        Project project = new Project();
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setGithubUrl(request.getGithubUrl());
        project.setOwner(owner);
        replaceTechStack(project, request.getTechStack());
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    @Override
    public ProjectResponseDTO replaceProject(Long id, UpdateProjectRequestDTO request) {
        Project project = projectRepository.findById(id).orElse(null);
        Developer owner = resolveOwner(request.getOwnerId());
        if (project == null || owner == null)
            return null;

        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setGithubUrl(request.getGithubUrl());
        project.setOwner(owner);
        replaceTechStack(project, request.getTechStack());
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    @Override
    public ProjectResponseDTO updateProject(Long id, PatchProjectRequestDTO request) {
        Project project = projectRepository.findById(id).orElse(null);
        if (project == null)
            return null;

        if (request.getProjectTitle() != null)
            project.setProjectTitle(request.getProjectTitle());
        if (request.getDescription() != null)
            project.setDescription(request.getDescription());
        if (request.getGithubUrl() != null)
            project.setGithubUrl(request.getGithubUrl());
        if (request.getOwnerId() != null) {
            Developer owner = resolveOwner(request.getOwnerId());
            if (owner == null)
                return null;
            project.setOwner(owner);
        }
        if (request.getTechStack() != null)
            replaceTechStack(project, request.getTechStack());
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    private Developer resolveOwner(Long ownerId) {
        if (ownerId == null || developerRepository == null)
            return null;
        return developerRepository.findById(ownerId).orElse(null);
    }

    private void replaceTechStack(Project project, List<String> names) {
        if (names == null) {
            project.setTechStack(List.of());
            return;
        }
        if (skillRepository == null)
            return;

        List<Skill> skills = new ArrayList<>();
        for (String name : names) {
            String trimmed = name == null ? "" : name.trim();
            if (trimmed.isEmpty())
                continue;
            skills.add(skillRepository.findByNameIgnoreCase(trimmed)
                    .orElseGet(() -> skillRepository.save(new Skill(trimmed, "Technology"))));
        }
        project.setTechStack(skills);
    }
}
