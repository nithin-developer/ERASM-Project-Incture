package com.demo.spring_erasm.dto.skill;

import com.demo.spring_erasm.enums.SkillLevel;

import jakarta.validation.constraints.NotNull;

public class EmployeeSkillRequest {

	@NotNull
	private Long skillId;

	@NotNull
	private SkillLevel skillLevel;

	@NotNull
	private Double experience;

	public Long getSkillId() {
		return skillId;
	}

	public void setSkillId(Long skillId) {
		this.skillId = skillId;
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
