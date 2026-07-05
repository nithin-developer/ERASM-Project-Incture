package com.demo.spring_erasm.dto.resource_request;

public class ResourceRequestSkillResponse {

	private String skillName;

	private Integer requiredCount;

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public Integer getRequiredCount() {
		return requiredCount;
	}

	public void setRequiredCount(Integer requiredCount) {
		this.requiredCount = requiredCount;
	}

}
