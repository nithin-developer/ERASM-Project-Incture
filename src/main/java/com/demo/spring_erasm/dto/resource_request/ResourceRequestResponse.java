package com.demo.spring_erasm.dto.resource_request;

import java.util.List;

import com.demo.spring_erasm.enums.RequestStatus;

public class ResourceRequestResponse {

	private Long requestId;

	private String projectName;

	private String requestedBy;

	private RequestStatus status;

	private String remarks;

	private List<ResourceRequestSkillResponse> skills;

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getRequestedBy() {
		return requestedBy;
	}

	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}

	public RequestStatus getStatus() {
		return status;
	}

	public void setStatus(RequestStatus status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<ResourceRequestSkillResponse> getSkills() {
		return skills;
	}

	public void setSkills(List<ResourceRequestSkillResponse> skills) {
		this.skills = skills;
	}

}
