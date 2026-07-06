package com.demo.spring_erasm.dto.dashboard;

public class DashboardResponse {

	private Long totalEmployees;
	private Long totalProjects;
	private Long totalSkills;
	private Long pendingRequests;
	private Long approvedRequests;
	private Long activeAllocations;
	private Long benchEmployees;

	public Long getTotalEmployees() {
		return totalEmployees;
	}

	public void setTotalEmployees(Long totalEmployees) {
		this.totalEmployees = totalEmployees;
	}

	public Long getTotalProjects() {
		return totalProjects;
	}

	public void setTotalProjects(Long totalProjects) {
		this.totalProjects = totalProjects;
	}

	public Long getTotalSkills() {
		return totalSkills;
	}

	public void setTotalSkills(Long totalSkills) {
		this.totalSkills = totalSkills;
	}

	public Long getPendingRequests() {
		return pendingRequests;
	}

	public void setPendingRequests(Long pendingRequests) {
		this.pendingRequests = pendingRequests;
	}

	public Long getApprovedRequests() {
		return approvedRequests;
	}

	public void setApprovedRequests(Long approvedRequests) {
		this.approvedRequests = approvedRequests;
	}

	public Long getActiveAllocations() {
		return activeAllocations;
	}

	public void setActiveAllocations(Long activeAllocations) {
		this.activeAllocations = activeAllocations;
	}

	public Long getBenchEmployees() {
		return benchEmployees;
	}

	public void setBenchEmployees(Long benchEmployees) {
		this.benchEmployees = benchEmployees;
	}

}
