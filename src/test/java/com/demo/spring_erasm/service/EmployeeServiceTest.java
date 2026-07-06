package com.demo.spring_erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demo.spring_erasm.dto.employee.EmployeeResponse;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Role;
import com.demo.spring_erasm.enums.RoleName;
import com.demo.spring_erasm.exception.EmployeeNotFoundException;
import com.demo.spring_erasm.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

	@InjectMocks
	private EmployeeService employeeService;

	@Mock
	private EmployeeRepository employeeRepository;

	@Test
	void shouldReturnEmployee() {
		Role role = new Role(RoleName.EMPLOYEE, "Employee role");
		Employee employee = new Employee("Nithin", "EMP001", "nithin@demo.com",
				"9876543210", "Developer", "Engineering", 3.5, role);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

		EmployeeResponse response = employeeService.getEmployeeById(1L);

		assertEquals("Nithin", response.getEmployeeName());
		assertEquals("EMP001", response.getEmployeeCode());
		assertEquals("Engineering", response.getDepartment());
		assertEquals(RoleName.EMPLOYEE, response.getRole());
	}

	@Test
	void shouldThrowWhenEmployeeNotFound() {
		when(employeeRepository.findById(100L)).thenReturn(Optional.empty());

		assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(100L));
	}

	@Test
	void shouldDeleteEmployee() {
		Role role = new Role(RoleName.EMPLOYEE, "Employee role");
		Employee employee = new Employee("Nithin", "EMP001", "nithin@demo.com",
				"9876543210", "Developer", "Engineering", 3.5, role);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

		employeeService.deleteEmployee(1L);

		verify(employeeRepository).delete(employee);
	}
}
