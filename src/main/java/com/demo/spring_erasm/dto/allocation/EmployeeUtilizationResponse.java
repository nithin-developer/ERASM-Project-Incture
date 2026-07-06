package com.demo.spring_erasm.dto.allocation;

public class EmployeeUtilizationResponse {

	private String employeeName;

	private Integer allocatedPercentage;

	private Integer benchPercentage;

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public Integer getAllocatedPercentage() {
		return allocatedPercentage;
	}

	public void setAllocatedPercentage(Integer allocatedPercentage) {
		this.allocatedPercentage = allocatedPercentage;
	}

	public Integer getBenchPercentage() {
		return benchPercentage;
	}

	public void setBenchPercentage(Integer benchPercentage) {
		this.benchPercentage = benchPercentage;
	}

}
