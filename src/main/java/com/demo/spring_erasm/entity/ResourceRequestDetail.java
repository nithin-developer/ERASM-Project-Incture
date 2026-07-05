package com.demo.spring_erasm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "resource_request_details")
public class ResourceRequestDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long requestDetailId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "request_id")
	private ResourceRequest resourceRequest;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "skill_id")
	private Skill skill;

	@Column(nullable = false)
	private Integer requiredCount;

	@Column(nullable = false)
	private Integer allocatedCount = 0;

	public Long getRequestDetailId() {
		return requestDetailId;
	}

	public void setRequestDetailId(Long requestDetailId) {
		this.requestDetailId = requestDetailId;
	}

	public ResourceRequest getResourceRequest() {
		return resourceRequest;
	}

	public void setResourceRequest(ResourceRequest resourceRequest) {
		this.resourceRequest = resourceRequest;
	}

	public Skill getSkill() {
		return skill;
	}

	public void setSkill(Skill skill) {
		this.skill = skill;
	}

	public Integer getRequiredCount() {
		return requiredCount;
	}

	public void setRequiredCount(Integer requiredCount) {
		this.requiredCount = requiredCount;
	}

	public Integer getAllocatedCount() {
		return allocatedCount;
	}

	public void setAllocatedCount(Integer allocatedCount) {
		this.allocatedCount = allocatedCount;
	}

}
