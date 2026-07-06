package com.demo.spring_erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.demo.spring_erasm.dto.common.PageResponse;
import com.demo.spring_erasm.dto.project.ProjectRequest;
import com.demo.spring_erasm.dto.project.ProjectResponse;
import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.exception.ProjectAlreadyExistsException;
import com.demo.spring_erasm.exception.ProjectNotFoundException;
import com.demo.spring_erasm.repository.ProjectRepository;

@Service
public class ProjectService {

	private static final Logger log = LoggerFactory.getLogger(ProjectService.class);

	@Autowired
	private ProjectRepository projectRepository;

	public static ProjectResponse mapToResponse(Project project) {

		ProjectResponse response = new ProjectResponse();
		response.setProjectId(project.getProjectId());
		response.setProjectName(project.getName());
		response.setClientName(project.getClientName());
		response.setStartDate(project.getStartDate());
		response.setEndDate(project.getEndDate());
		response.setTechnologyStack(project.getTechnologyStack());
		response.setBudget(project.getBudget());
		response.setStatus(project.getStatus());

		return response;
	}

	public ProjectResponse createProject(ProjectRequest request) {

		if (projectRepository.existsByName(request.getProjectName())) {
			throw new ProjectAlreadyExistsException("Project already exists.");
		}

		Project project = new Project();

		project.setName(request.getProjectName());
		project.setClientName(request.getClientName());
		project.setStartDate(request.getStartDate());
		project.setEndDate(request.getEndDate());
		project.setTechnologyStack(request.getTechnologyStack());
		project.setBudget(request.getBudget());
		project.setStatus(request.getStatus());

		projectRepository.save(project);

		log.info("Project created successfully: {} (Client: {})", request.getProjectName(), request.getClientName());

		return mapToResponse(project);

	}

	public List<ProjectResponse> getAllProjects() {

		return projectRepository.findAll().stream().map(ProjectService::mapToResponse).toList();

	}

	public PageResponse<ProjectResponse> getProjects(int page, int size, String sortBy, String direction,
			String keyword) {

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<Project> projectPage;

		if (keyword == null || keyword.isBlank()) {
			projectPage = projectRepository.findAll(pageable);
		} else {
			projectPage = projectRepository.findByNameContainingIgnoreCaseOrClientNameContainingIgnoreCase(keyword,
					keyword, pageable);
		}

		List<ProjectResponse> projects = projectPage.getContent().stream().map(ProjectService::mapToResponse).toList();

		PageResponse<ProjectResponse> response = new PageResponse<>();
		response.setContent(projects);
		response.setPage(projectPage.getNumber());
		response.setSize(projectPage.getSize());
		response.setTotalElements(projectPage.getTotalElements());
		response.setTotalPages(projectPage.getTotalPages());
		response.setFirst(projectPage.isFirst());
		response.setLast(projectPage.isLast());

		return response;

	}

	public ProjectResponse getProjectById(Long id) {

		Project project = projectRepository.findById(id)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found."));

		return mapToResponse(project);

	}

	public ProjectResponse updateProject(Long id, ProjectRequest request) {

		Project project = projectRepository.findById(id)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found."));

		if (!project.getName().equalsIgnoreCase(request.getProjectName())
				&& projectRepository.existsByName(request.getProjectName())) {

			throw new ProjectAlreadyExistsException("Project already exists.");
		}

		project.setName(request.getProjectName());
		project.setClientName(request.getClientName());
		project.setStartDate(request.getStartDate());
		project.setEndDate(request.getEndDate());
		project.setTechnologyStack(request.getTechnologyStack());
		project.setBudget(request.getBudget());
		project.setStatus(request.getStatus());

		projectRepository.save(project);

		return mapToResponse(project);

	}

	public void deleteProject(Long id) {

		Project project = projectRepository.findById(id)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found."));

		projectRepository.delete(project);

	}

}
