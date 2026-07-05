package com.demo.spring_erasm.dto.project;

import java.time.LocalDate;

import com.demo.spring_erasm.enums.ProjectStatus;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ProjectRequest {

	@NotBlank(message = "Project name is required.")
	private String projectName;

	@NotBlank(message = "Client name is required.")
	private String clientName;

	@NotNull(message = "Start date is required.")
	private LocalDate startDate;

	@Future(message = "End date must be in the future.")
	private LocalDate endDate;

	@NotBlank(message = "Technology stack is required.")
	private String technologyStack;

	@Positive(message = "Budget must be greater than zero.")
	private Double budget;

	@NotNull(message = "Project status is required.")
	private ProjectStatus status;

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getTechnologyStack() {
		return technologyStack;
	}

	public void setTechnologyStack(String technologyStack) {
		this.technologyStack = technologyStack;
	}

	public Double getBudget() {
		return budget;
	}

	public void setBudget(Double budget) {
		this.budget = budget;
	}

	public ProjectStatus getStatus() {
		return status;
	}

	public void setStatus(ProjectStatus status) {
		this.status = status;
	}

}
