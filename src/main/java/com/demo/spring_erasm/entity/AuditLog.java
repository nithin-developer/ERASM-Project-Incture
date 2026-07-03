package com.demo.spring_erasm.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "audit_logs")
public class AuditLog extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long auditId;

	@Column(nullable = false)
	private String action;

	@Column(nullable = false)
	private String performedBy;

	@Column(nullable = false)
	private LocalDateTime actionTime;

	@Column(length = 1000)
	private String description;

	public Long getAuditId() {
		return auditId;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getPerformedBy() {
		return performedBy;
	}

	public void setPerformedBy(String performedBy) {
		this.performedBy = performedBy;
	}

	public LocalDateTime getActionTime() {
		return actionTime;
	}

	public void setActionTime(LocalDateTime actionTime) {
		this.actionTime = actionTime;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public AuditLog(String action, String performedBy, LocalDateTime actionTime, String description) {
		this.action = action;
		this.performedBy = performedBy;
		this.actionTime = actionTime;
		this.description = description;
	}

	public AuditLog() {
	}

}
