package com.demo.spring_erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.common.PageResponse;
import com.demo.spring_erasm.dto.project.ProjectRequest;
import com.demo.spring_erasm.dto.project.ProjectResponse;
import com.demo.spring_erasm.service.ProjectService;
import com.demo.spring_erasm.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

	@Autowired
	private ProjectService projectService;

	@PostMapping
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<ProjectResponse>> createProject(@Valid @RequestBody ProjectRequest request) {

		ProjectResponse response = projectService.createProject(request);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Project created successfully.", response));
	}

	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<List<ProjectResponse>>> getAllProjects() {

		List<ProjectResponse> response = projectService.getAllProjects();

		return ResponseEntity.ok(new ApiResponse<>(true, "Projects fetched successfully.", response));
	}

	@GetMapping("/page")
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<PageResponse<ProjectResponse>>> getProjects(
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "name") String sortBy,
			@RequestParam(defaultValue = "asc") String direction,
			@RequestParam(required = false) String keyword) {

		return ResponseEntity.ok(new ApiResponse<>(true, "Projects fetched successfully.",
				projectService.getProjects(page, size, sortBy, direction, keyword)));
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	public ResponseEntity<ApiResponse<ProjectResponse>> getProjectById(@PathVariable Long id) {

		ProjectResponse response = projectService.getProjectById(id);

		return ResponseEntity.ok(new ApiResponse<>(true, "Project fetched successfully.", response));
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER')")
	public ResponseEntity<ApiResponse<ProjectResponse>> updateProject(@PathVariable Long id,
			@Valid @RequestBody ProjectRequest request) {

		ProjectResponse response = projectService.updateProject(id, request);

		return ResponseEntity.ok(new ApiResponse<>(true, "Project updated successfully.", response));
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<Object>> deleteProject(@PathVariable Long id) {

		projectService.deleteProject(id);

		return ResponseEntity.ok(new ApiResponse<>(true, "Project deleted successfully.", null));
	}
}
