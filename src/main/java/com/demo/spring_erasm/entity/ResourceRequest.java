package com.demo.spring_erasm.entity;

import java.util.ArrayList;
import java.util.List;

import com.demo.spring_erasm.enums.RequestStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "resource_requests")
public class ResourceRequest extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long requestId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "project_id")
	private Project project;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "requested_by")
	private Employee requestedBy;

	@Enumerated(EnumType.STRING)
	private RequestStatus status;

	@Column(length = 500)
	private String remarks;

	@OneToMany(mappedBy = "resourceRequest", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ResourceRequestDetail> requestDetails = new ArrayList<>();

}
