package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this(developerRepository, null);
    }

    @Autowired
    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream().map(DeveloperResponseDTO::from).toList();
    }

    @Override
    public DeveloperResponseDTO getDeveloperById(Long developerId) {
        Developer developer = findDeveloper(developerId);
        return DeveloperResponseDTO.from(developer);
    }

    @Override
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill).stream()
                .map(DeveloperResponseDTO::from).toList();
    }

    @Override
    public DeveloperResponseDTO createDeveloper(CreateDeveloperRequestDTO request) {
        if (developerRepository.existsByEmailOrPhoneNumber(request.getEmail(), request.getPhoneNumber())) {
            return null;
        }

        Developer developer = new Developer();
        copyCreateValues(developer, request);
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long id, UpdateDeveloperRequestDTO request) {
        Developer developer = developerRepository.findById(id).orElse(null);
        if (developer == null)
            return null;
        if (emailOrPhoneBelongsToAnother(developer, request.getEmail(), request.getPhoneNumber()))
            throw new IllegalStateException("Email or phone number already exists");

        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setGitHubURL(request.getGithubUrl());
        replaceSkills(developer, request.getSkills());
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(Long id, PatchDeveloperRequestDTO request) {
        Developer developer = developerRepository.findById(id).orElse(null);
        if (developer == null)
            return null;

        if (request.isPresent("name") && request.getName() == null)
            throw new IllegalArgumentException("name cannot be null");
        if (request.isPresent("email") && request.getEmail() == null)
            throw new IllegalArgumentException("email cannot be null");
        if (request.isPresent("phoneNumber") && request.getPhoneNumber() == null)
            throw new IllegalArgumentException("phoneNumber cannot be null");
        if (request.isPresent("bio") && request.getBio() == null)
            throw new IllegalArgumentException("bio cannot be null");
        if (request.isPresent("yearsOfExperience") && request.getYearsOfExperience() == null)
            throw new IllegalArgumentException("yearsOfExperience cannot be null");

        if (request.isPresent("name"))
            developer.setName(request.getName());
        if (request.isPresent("email"))
            developer.setEmail(request.getEmail());
        if (request.isPresent("phoneNumber"))
            developer.setPhoneNumber(request.getPhoneNumber());
        if (request.isPresent("bio"))
            developer.setBio(request.getBio());
        if (request.isPresent("yearsOfExperience"))
            developer.setYearsOfExperience(request.getYearsOfExperience());
        if (request.isPresent("githubUrl"))
            developer.setGitHubURL(request.getGithubUrl());
        if (request.isPresent("linkedInUrl"))
            developer.setLinkedInURL(request.getLinkedInUrl());
        if (request.isPresent("skills"))
            replaceSkills(developer, request.getSkills());
        if (emailOrPhoneBelongsToAnother(developer, developer.getEmail(), developer.getPhoneNumber()))
            throw new IllegalStateException("Email or phone number already exists");

        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    private Developer findDeveloper(Long id) {
        return developerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Developer", "id", id));
    }

    private void copyCreateValues(Developer developer, CreateDeveloperRequestDTO request) {
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setGitHubURL(request.getGithubUrl());
    }

    private boolean emailOrPhoneBelongsToAnother(Developer developer, String email, String phone) {
        var byEmail = developerRepository.findByEmail(email);
        if (byEmail.isPresent() && !byEmail.get().getDeveloperId().equals(developer.getDeveloperId()))
            return true;
        var byPhone = developerRepository.findByPhoneNumber(phone);
        return byPhone.isPresent() && !byPhone.get().getDeveloperId().equals(developer.getDeveloperId());
    }

    private void replaceSkills(Developer developer, List<String> names) {
        if (names == null) {
            if (developer.getSkills() == null) {
                developer.addSkills(List.of());
            } else {
                developer.getSkills().clear();
            }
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
                    .orElseGet(() -> skillRepository.save(new Skill(trimmed, "General"))));
        }
        if (developer.getSkills() == null) {
            developer.addSkills(skills);
        } else {
            developer.getSkills().clear();
            developer.getSkills().addAll(skills);
        }
    }
}
