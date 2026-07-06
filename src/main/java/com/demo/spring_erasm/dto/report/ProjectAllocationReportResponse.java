package com.demo.spring_erasm.dto.report;

public class ProjectAllocationReportResponse {

	private Long projectId;

	private String projectName;

	private String clientName;

	private Long totalAllocatedEmployees;

	private Integer totalAllocationPercentage;

	public ProjectAllocationReportResponse() {

	}

	public ProjectAllocationReportResponse(Long projectId, String projectName, String clientName,
			Long totalAllocatedEmployees, Integer totalAllocationPercentage) {
		this.projectId = projectId;
		this.projectName = projectName;
		this.clientName = clientName;
		this.totalAllocatedEmployees = totalAllocatedEmployees;
		this.totalAllocationPercentage = totalAllocationPercentage;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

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

	public Long getTotalAllocatedEmployees() {
		return totalAllocatedEmployees;
	}

	public void setTotalAllocatedEmployees(Long totalAllocatedEmployees) {
		this.totalAllocatedEmployees = totalAllocatedEmployees;
	}

	public Integer getTotalAllocationPercentage() {
		return totalAllocationPercentage;
	}

	public void setTotalAllocationPercentage(Integer totalAllocationPercentage) {
		this.totalAllocationPercentage = totalAllocationPercentage;
	}

}