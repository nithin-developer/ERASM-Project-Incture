package com.demo.spring_erasm.dto.report;

public class SkillInventoryReportResponse {

	private String skillName;

	private Long employeeCount;

	public SkillInventoryReportResponse() {

	}

	public SkillInventoryReportResponse(String skillName, Long employeeCount) {
		this.skillName = skillName;
		this.employeeCount = employeeCount;
	}

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public Long getEmployeeCount() {
		return employeeCount;
	}

	public void setEmployeeCount(Long employeeCount) {
		this.employeeCount = employeeCount;
	}

}