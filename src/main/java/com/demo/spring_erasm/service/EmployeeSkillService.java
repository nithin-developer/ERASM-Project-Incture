package com.demo.spring_erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.skill.EmployeeSkillRequest;
import com.demo.spring_erasm.dto.skill.EmployeeSkillResponse;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.EmployeeSkill;
import com.demo.spring_erasm.entity.Skill;
import com.demo.spring_erasm.exception.EmployeeNotFoundException;
import com.demo.spring_erasm.exception.EmployeeSkillAlreadyExistsException;
import com.demo.spring_erasm.exception.EmployeeSkillNotFoundException;
import com.demo.spring_erasm.exception.SkillNotFoundException;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.EmployeeSkillRepository;
import com.demo.spring_erasm.repository.SkillRepository;

@Service
public class EmployeeSkillService {

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private SkillRepository skillRepository;

    public EmployeeSkillResponse mapToResponse(EmployeeSkill employeeSkill) {
        EmployeeSkillResponse response = new EmployeeSkillResponse();
        response.setEmployeeSkillId(employeeSkill.getEmployeeSkillId());
        response.setSkillLevel(employeeSkill.getSkillLevel());
        response.setExperience(employeeSkill.getExperience());
        response.setSkillName(employeeSkill.getSkill().getName());
        return response;
    }

    public EmployeeSkillResponse addSkill(Authentication authentication,
            EmployeeSkillRequest request) {

        String email = authentication.getName();

        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

        Skill skill = skillRepository.findById(request.getSkillId())
                .orElseThrow(() -> new SkillNotFoundException("Skill not found."));

        if (employeeSkillRepository.existsByEmployeeAndSkill(employee, skill)) {
            throw new EmployeeSkillAlreadyExistsException(
                    "Skill already added.");
        }

        EmployeeSkill employeeSkill = new EmployeeSkill();

        employeeSkill.setEmployee(employee);
        employeeSkill.setSkill(skill);
        employeeSkill.setSkillLevel(request.getSkillLevel());
        employeeSkill.setExperience(request.getExperience());

        employeeSkillRepository.save(employeeSkill);

        return mapToResponse(employeeSkill);

    }

    public List<EmployeeSkillResponse> getMySkills(
            Authentication authentication) {

        String email = authentication.getName();

        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

        return employeeSkillRepository.findByEmployee(employee)
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    public EmployeeSkillResponse updateSkill(
            Authentication authentication,
            Long id,
            EmployeeSkillRequest request) {

        String email = authentication.getName();

        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

        EmployeeSkill employeeSkill = employeeSkillRepository.findByEmployeeSkillIdAndEmployee(id, employee)
                .orElseThrow(() -> new EmployeeSkillNotFoundException(
                        "Employee skill not found."));

        employeeSkill.setSkillLevel(request.getSkillLevel());
        employeeSkill.setExperience(request.getExperience());

        employeeSkillRepository.save(employeeSkill);

        return mapToResponse(employeeSkill);

    }

    public void deleteSkill(Authentication authentication,
            Long id) {

        String email = authentication.getName();

        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

        EmployeeSkill employeeSkill = employeeSkillRepository.findByEmployeeSkillIdAndEmployee(id, employee)
                .orElseThrow(() -> new EmployeeSkillNotFoundException(
                        "Employee skill not found."));

        employeeSkillRepository.delete(employeeSkill);

    }
}
