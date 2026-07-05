package com.demo.spring_erasm.dto.resource_request;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class ResourceRequestRequest {

	@NotNull
	private Long projectId;

	private String remarks;

	@NotEmpty
	private List<ResourceRequestSkillRequest> skills;

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<ResourceRequestSkillRequest> getSkills() {
		return skills;
	}

	public void setSkills(List<ResourceRequestSkillRequest> skills) {
		this.skills = skills;
	}

}
