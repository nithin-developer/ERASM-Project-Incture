package com.demo.spring_erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.employee.EmployeeRequest;
import com.demo.spring_erasm.dto.employee.EmployeeResponse;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.exception.EmployeeNotFoundException;
import com.demo.spring_erasm.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	public static EmployeeResponse mapToResponse(Employee employee) {

		EmployeeResponse employeeResponse = new EmployeeResponse();
		employeeResponse.setEmployeeId(employee.getEmployeeId());
		employeeResponse.setEmployeeCode(employee.getEmployeeCode());
		employeeResponse.setEmployeeName(employee.getEmployeeName());
		employeeResponse.setEmail(employee.getEmail());
		employeeResponse.setDesignation(employee.getDesignation());
		employeeResponse.setDepartment(employee.getDepartment());
		employeeResponse.setExperience(employee.getExperience());
		employeeResponse.setPhoneNumber(employee.getPhoneNumber());
		employeeResponse.setRole(employee.getRole().getRoleName());

		return employeeResponse;
	}

	public List<EmployeeResponse> getAllEmployees() {

		return employeeRepository.findAll().stream().map(EmployeeService::mapToResponse).toList();

	}

	public EmployeeResponse getEmployeeById(Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee is not found."));

		return mapToResponse(employee);

	}

	public EmployeeResponse getProfile(Authentication authentication) {

		String email = authentication.getName();
		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee is not found."));

		return mapToResponse(employee);

	}

	public EmployeeResponse updateProfile(Authentication authentication, EmployeeRequest request) {

		String email = authentication.getName();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee is not found."));

		employee.setEmployeeName(request.getEmployeeName());
		employee.setDesignation(request.getDesignation());
		employee.setDepartment(request.getDepartment());
		employee.setPhoneNumber(request.getPhoneNumber());
		employee.setExperience(request.getExperience());

		employeeRepository.save(employee);

		return mapToResponse(employee);

	}

	public void deleteEmployee(Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee is not found."));

		employeeRepository.delete(employee);

	}
}
