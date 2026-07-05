package com.demo.spring_erasm.dto.allocation;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AllocationRequest {

	@NotNull(message = "Employee is required.")
	private Long employeeId;

	@NotNull(message = "Request detail is required.")
	private Long requestDetailId;

	@NotNull(message = "Allocation percentage is required.")
	@Min(value = 1, message = "Minimum allocation is 1%.")
	@Max(value = 100, message = "Maximum allocation is 100%.")
	private Integer allocationPercentage;

	@NotNull(message = "Start date is required.")
	private LocalDate startDate;

	private LocalDate endDate;

	@NotNull(message = "Billable flag is required.")
	private Boolean billable;

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public Long getRequestDetailId() {
		return requestDetailId;
	}

	public void setRequestDetailId(Long requestDetailId) {
		this.requestDetailId = requestDetailId;
	}

	public Integer getAllocationPercentage() {
		return allocationPercentage;
	}

	public void setAllocationPercentage(Integer allocationPercentage) {
		this.allocationPercentage = allocationPercentage;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public Boolean getBillable() {
		return billable;
	}

	public void setBillable(Boolean billable) {
		this.billable = billable;
	}

}
