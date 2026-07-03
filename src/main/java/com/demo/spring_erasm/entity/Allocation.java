package com.demo.spring_erasm.entity;

import java.time.LocalDate;

import com.demo.spring_erasm.enums.AllocationStatus;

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
@Table(name = "allocations")
public class Allocation extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long allocationId;

	@ManyToOne
	@JoinColumn(name = "employee_id", nullable = false)
	private Employee employee;

	@ManyToOne
	@JoinColumn(name = "project_id", nullable = false)
	private Project project;

	@Column(nullable = false)
	private Integer allocationPercentage;

	private Boolean billable;

	private LocalDate allocationStartDate;

	private LocalDate allocationEndDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private AllocationStatus status;

	public Long getAllocationId() {
		return allocationId;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	public Integer getAllocationPercentage() {
		return allocationPercentage;
	}

	public void setAllocationPercentage(Integer allocationPercentage) {
		this.allocationPercentage = allocationPercentage;
	}

	public Boolean getBillable() {
		return billable;
	}

	public void setBillable(Boolean billable) {
		this.billable = billable;
	}

	public LocalDate getAllocationStartDate() {
		return allocationStartDate;
	}

	public void setAllocationStartDate(LocalDate allocationStartDate) {
		this.allocationStartDate = allocationStartDate;
	}

	public LocalDate getAllocationEndDate() {
		return allocationEndDate;
	}

	public void setAllocationEndDate(LocalDate allocationEndDate) {
		this.allocationEndDate = allocationEndDate;
	}

	public AllocationStatus getStatus() {
		return status;
	}

	public void setStatus(AllocationStatus status) {
		this.status = status;
	}

	public Allocation(Employee employee, Project project, Integer allocationPercentage, Boolean billable,
			LocalDate allocationStartDate, LocalDate allocationEndDate, AllocationStatus status) {
		this.employee = employee;
		this.project = project;
		this.allocationPercentage = allocationPercentage;
		this.billable = billable;
		this.allocationStartDate = allocationStartDate;
		this.allocationEndDate = allocationEndDate;
		this.status = status;
	}

	public Allocation() {

	}

}
