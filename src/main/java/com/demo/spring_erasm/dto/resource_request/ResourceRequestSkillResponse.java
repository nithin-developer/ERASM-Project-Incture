package com.demo.spring_erasm.dto.resource_request;

public class ResourceRequestSkillResponse {

	private Long skillId;

	private String skillName;

	private Integer requiredCount;

	private Integer allocatedCount;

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

	public Long getSkillId() {
		return skillId;
	}

	public void setSkillId(Long skillId) {
		this.skillId = skillId;
	}

	public Integer getAllocatedCount() {
		return allocatedCount;
	}

	public void setAllocatedCount(Integer allocatedCount) {
		this.allocatedCount = allocatedCount;
	}

}
