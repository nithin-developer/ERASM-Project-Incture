package com.demo.spring_erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demo.spring_erasm.dto.project.ProjectRequest;
import com.demo.spring_erasm.dto.project.ProjectResponse;
import com.demo.spring_erasm.entity.Project;
import com.demo.spring_erasm.enums.ProjectStatus;
import com.demo.spring_erasm.exception.ProjectAlreadyExistsException;
import com.demo.spring_erasm.exception.ProjectNotFoundException;
import com.demo.spring_erasm.repository.ProjectRepository;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

	@InjectMocks
	private ProjectService projectService;

	@Mock
	private ProjectRepository projectRepository;

	private ProjectRequest buildProjectRequest() {
		ProjectRequest request = new ProjectRequest();
		request.setProjectName("ERASM Portal");
		request.setClientName("Acme Corp");
		request.setStartDate(LocalDate.of(2026, 1, 1));
		request.setEndDate(LocalDate.of(2026, 12, 31));
		request.setTechnologyStack("Spring Boot, React");
		request.setBudget(500000.0);
		request.setStatus(ProjectStatus.ACTIVE);
		return request;
	}

	@Test
	void shouldCreateProject() {
		ProjectRequest request = buildProjectRequest();

		when(projectRepository.existsByName("ERASM Portal")).thenReturn(false);
		when(projectRepository.save(any(Project.class))).thenAnswer(invocation -> invocation.getArgument(0));

		ProjectResponse response = projectService.createProject(request);

		assertEquals("ERASM Portal", response.getProjectName());
		assertEquals("Acme Corp", response.getClientName());
		assertEquals(ProjectStatus.ACTIVE, response.getStatus());
		verify(projectRepository).save(any(Project.class));
	}

	@Test
	void shouldThrowWhenDuplicateProject() {
		ProjectRequest request = buildProjectRequest();

		when(projectRepository.existsByName("ERASM Portal")).thenReturn(true);

		assertThrows(ProjectAlreadyExistsException.class, () -> projectService.createProject(request));
	}

	@Test
	void shouldUpdateProject() {
		Project existing = new Project("Old Project", "Old Client",
				LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 31),
				"Java", 100000.0, ProjectStatus.PLANNED);

		ProjectRequest request = buildProjectRequest();

		when(projectRepository.findById(1L)).thenReturn(Optional.of(existing));
		when(projectRepository.existsByName("ERASM Portal")).thenReturn(false);
		when(projectRepository.save(any(Project.class))).thenAnswer(invocation -> invocation.getArgument(0));

		ProjectResponse response = projectService.updateProject(1L, request);

		assertEquals("ERASM Portal", response.getProjectName());
		assertEquals("Acme Corp", response.getClientName());
		assertEquals(ProjectStatus.ACTIVE, response.getStatus());
	}

	@Test
	void shouldDeleteProject() {
		Project project = new Project("Test Project", "Client",
				LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31),
				"Java", 100000.0, ProjectStatus.ACTIVE);

		when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

		projectService.deleteProject(1L);

		verify(projectRepository).delete(project);
	}
}
