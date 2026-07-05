package com.demo.spring_erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.skill.SkillRequest;
import com.demo.spring_erasm.dto.skill.SkillResponse;
import com.demo.spring_erasm.entity.Skill;
import com.demo.spring_erasm.exception.SkillAlreadyExistsException;
import com.demo.spring_erasm.exception.SkillNotFoundException;
import com.demo.spring_erasm.repository.SkillRepository;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    public SkillResponse mapToResponse(Skill skill) {
        return new SkillResponse(skill.getSkillId(), skill.getName(), skill.getDescription());
    }

    public SkillResponse addSkill(SkillRequest request) {

        if (skillRepository.existsBySkillName(request.getSkillName())) {
            throw new SkillAlreadyExistsException("Skill already exists.");
        }

        Skill skill = new Skill();

        skill.setName(request.getSkillName());
        skill.setDescription(request.getDescription());

        skillRepository.save(skill);

        return mapToResponse(skill);

    }

    public List<SkillResponse> getAllSkills() {

        return skillRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    public SkillResponse getSkillById(Long id) {

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new SkillNotFoundException("Skill not found."));

        return mapToResponse(skill);

    }

    public SkillResponse updateSkill(Long id, SkillRequest request) {

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new SkillNotFoundException("Skill not found."));

        if (!skill.getName().equalsIgnoreCase(request.getSkillName())
                && skillRepository.existsBySkillName(request.getSkillName())) {
            throw new SkillAlreadyExistsException("Skill already exists.");
        }

        skill.setName(request.getSkillName());
        skill.setDescription(request.getDescription());

        skillRepository.save(skill);

        return mapToResponse(skill);

    }

    public void deleteSkill(Long id) {

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new SkillNotFoundException("Skill not found."));

        skillRepository.delete(skill);

    }
}
