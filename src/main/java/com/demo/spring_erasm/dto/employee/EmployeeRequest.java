package com.demo.spring_erasm.dto.employee;

import jakarta.validation.constraints.NotBlank;

public class EmployeeRequest {

	@NotBlank
	private String employeeName;

	@NotBlank
	private String designation;

	@NotBlank
	private String department;

	@NotBlank
	private String phoneNumber;

	private Double experience;

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Double getExperience() {
		return experience;
	}

	public void setExperience(Double experience) {
		this.experience = experience;
	}

}
