package com.demo.spring_erasm.dto.skill;

import com.demo.spring_erasm.enums.SkillLevel;

public class EmployeeSkillResponse {

	private Long employeeSkillId;
	private String skillName;
	private SkillLevel skillLevel;
	private Double experience;

	public Long getEmployeeSkillId() {
		return employeeSkillId;
	}

	public void setEmployeeSkillId(Long employeeSkillId) {
		this.employeeSkillId = employeeSkillId;
	}

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public SkillLevel getSkillLevel() {
		return skillLevel;
	}

	public void setSkillLevel(SkillLevel skillLevel) {
		this.skillLevel = skillLevel;
	}

	public Double getExperience() {
		return experience;
	}

	public void setExperience(Double experience) {
		this.experience = experience;
	}

}
