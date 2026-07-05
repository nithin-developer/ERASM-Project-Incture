package com.demo.spring_erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.skill.EmployeeSkillRequest;
import com.demo.spring_erasm.dto.skill.EmployeeSkillResponse;
import com.demo.spring_erasm.service.EmployeeSkillService;
import com.demo.spring_erasm.utils.ApiResponse;

@RestController
@RequestMapping("/api/employee-skills")
public class EmployeeSkillController {

    @Autowired
    private EmployeeSkillService employeeSkillService;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeSkillResponse>> addSkill(
            Authentication authentication,
            @RequestBody EmployeeSkillRequest request) {

        EmployeeSkillResponse response = employeeSkillService.addSkill(authentication, request);

        ApiResponse<EmployeeSkillResponse> apiResponse = new ApiResponse<>(true, "Skill added successfully.", response);

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeSkillResponse>>> getMySkills(
            Authentication authentication) {

        List<EmployeeSkillResponse> skills = employeeSkillService.getMySkills(authentication);

        ApiResponse<List<EmployeeSkillResponse>> apiResponse = new ApiResponse<>(true,
                "Skills retrieved successfully.", skills);

        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeSkillResponse>> updateSkill(
            Authentication authentication,
            @PathVariable Long id,
            @RequestBody EmployeeSkillRequest request) {

        EmployeeSkillResponse response = employeeSkillService.updateSkill(authentication, id, request);

        ApiResponse<EmployeeSkillResponse> apiResponse = new ApiResponse<>(true, "Skill updated successfully.",
                response);

        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSkill(
            Authentication authentication,
            @PathVariable Long id) {

        employeeSkillService.deleteSkill(authentication, id);

        ApiResponse<Void> apiResponse = new ApiResponse<>(true, "Skill deleted successfully.", null);

        return ResponseEntity.ok(apiResponse);
    }
}