package com.demo.spring_erasm.dto.report;

import java.time.LocalDate;

import com.demo.spring_erasm.enums.RequestStatus;

public class ResourceRequestReportResponse {

	private Long requestId;

	private String projectName;

	private String requestedBy;

	private RequestStatus status;

	private LocalDate requestDate;

	public ResourceRequestReportResponse() {

	}

	public ResourceRequestReportResponse(Long requestId, String projectName, String requestedBy, RequestStatus status,
			LocalDate requestDate) {
		this.requestId = requestId;
		this.projectName = projectName;
		this.requestedBy = requestedBy;
		this.status = status;
		this.requestDate = requestDate;
	}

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

	public LocalDate getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(LocalDate requestDate) {
		this.requestDate = requestDate;
	}

}