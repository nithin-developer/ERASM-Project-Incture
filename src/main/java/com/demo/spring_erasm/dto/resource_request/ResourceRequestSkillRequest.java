package com.demo.spring_erasm.dto.resource_request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ResourceRequestSkillRequest {

	@NotNull(message = "Skill is required.")
	private Long skillId;

	@NotNull(message = "Required count is required.")
	@Min(value = 1, message = "Required count must be at least 1.")
	private Integer requiredCount;

	public Long getSkillId() {
		return skillId;
	}

	public void setSkillId(Long skillId) {
		this.skillId = skillId;
	}

	public Integer getRequiredCount() {
		return requiredCount;
	}

	public void setRequiredCount(Integer requiredCount) {
		this.requiredCount = requiredCount;
	}

}
