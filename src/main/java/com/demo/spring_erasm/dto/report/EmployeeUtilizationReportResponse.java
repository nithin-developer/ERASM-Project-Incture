package com.demo.spring_erasm.dto.report;

public class EmployeeUtilizationReportResponse {

	private Long employeeId;

	private String employeeCode;

	private String employeeName;

	private Integer allocatedPercentage;

	private Integer benchPercentage;

	public EmployeeUtilizationReportResponse() {

	}

	public EmployeeUtilizationReportResponse(Long employeeId, String employeeCode, String employeeName,
			Integer allocatedPercentage, Integer benchPercentage) {
		this.employeeId = employeeId;
		this.employeeCode = employeeCode;
		this.employeeName = employeeName;
		this.allocatedPercentage = allocatedPercentage;
		this.benchPercentage = benchPercentage;
	}

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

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