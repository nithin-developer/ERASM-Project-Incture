package com.demo.spring_erasm.entity;

import com.demo.spring_erasm.enums.RequestStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "resource_requests")
public class ResourceRequest extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long requestId;

	@ManyToOne
	@JoinColumn(name = "project_id", nullable = false)
	private Project project;

	@ManyToOne
	@JoinColumn(name = "skill_id", nullable = false)
	private Skill skill;

	@Column(nullable = false)
	private Integer requiredCount;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private RequestStatus status;

	public Long getRequestId() {
		return requestId;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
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

	public RequestStatus getStatus() {
		return status;
	}

	public void setStatus(RequestStatus status) {
		this.status = status;
	}

	public ResourceRequest(Project project, Skill skill, Integer requiredCount, RequestStatus status) {
		this.project = project;
		this.skill = skill;
		this.requiredCount = requiredCount;
		this.status = status;
	}

	public ResourceRequest() {

	}

}
