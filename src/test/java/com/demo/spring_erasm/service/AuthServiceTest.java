package com.demo.spring_erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.demo.spring_erasm.dto.auth.LoginRequest;
import com.demo.spring_erasm.dto.auth.LoginResponse;
import com.demo.spring_erasm.dto.auth.RegisterRequest;
import com.demo.spring_erasm.dto.auth.RegisterResponse;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Role;
import com.demo.spring_erasm.entity.User;
import com.demo.spring_erasm.enums.RoleName;
import com.demo.spring_erasm.exception.RoleNotFoundException;
import com.demo.spring_erasm.exception.UserAlreadyExistsException;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.RoleRepository;
import com.demo.spring_erasm.repository.UserRepository;
import com.demo.spring_erasm.security.JwtService;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

	@InjectMocks
	private AuthService authService;

	@Mock
	private UserRepository userRepository;

	@Mock
	private EmployeeRepository employeeRepository;

	@Mock
	private RoleRepository roleRepository;

	@Mock
	private PasswordEncoder passwordEncoder;

	@Mock
	private AuthenticationManager authenticationManager;

	@Mock
	private JwtService jwtService;

	@Test
	void shouldRegisterSuccessfully() {
		RegisterRequest request = new RegisterRequest();
		request.setEmployeeName("Nithin");
		request.setEmployeeCode("EMP001");
		request.setEmail("nithin@demo.com");
		request.setPassword("password123");
		request.setRoleName(RoleName.EMPLOYEE);
		request.setDesignation("Developer");
		request.setDepartment("Engineering");
		request.setPhoneNumber("9876543210");

		Role role = new Role(RoleName.EMPLOYEE, "Employee role");

		when(userRepository.existsByEmail("nithin@demo.com")).thenReturn(false);
		when(employeeRepository.existsByEmployeeCode("EMP001")).thenReturn(false);
		when(roleRepository.findByRoleName(RoleName.EMPLOYEE)).thenReturn(Optional.of(role));
		when(passwordEncoder.encode("password123")).thenReturn("encoded_password");
		when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> invocation.getArgument(0));
		when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

		RegisterResponse response = authService.register(request);

		assertEquals("nithin@demo.com", response.getEmail());
		assertEquals("Nithin", response.getEmployeeName());
		assertEquals("EMP001", response.getEmployeeCode());
		verify(employeeRepository).save(any(Employee.class));
		verify(userRepository).save(any(User.class));
	}

	@Test
	void shouldThrowWhenEmailAlreadyExists() {
		RegisterRequest request = new RegisterRequest();
		request.setEmail("existing@demo.com");

		when(userRepository.existsByEmail("existing@demo.com")).thenReturn(true);

		assertThrows(UserAlreadyExistsException.class, () -> authService.register(request));
	}

	@Test
	void shouldThrowWhenRoleNotFound() {
		RegisterRequest request = new RegisterRequest();
		request.setEmail("nithin@demo.com");
		request.setEmployeeCode("EMP002");
		request.setRoleName(RoleName.ADMIN);

		when(userRepository.existsByEmail("nithin@demo.com")).thenReturn(false);
		when(employeeRepository.existsByEmployeeCode("EMP002")).thenReturn(false);
		when(roleRepository.findByRoleName(RoleName.ADMIN)).thenReturn(Optional.empty());

		assertThrows(RoleNotFoundException.class, () -> authService.register(request));
	}

	@Test
	void shouldLoginSuccessfully() {
		LoginRequest loginRequest = new LoginRequest();
		loginRequest.setEmail("nithin@demo.com");
		loginRequest.setPassword("password123");

		Role role = new Role(RoleName.EMPLOYEE, "Employee role");
		Employee employee = new Employee();
		employee.setEmployeeName("Nithin");
		employee.setRole(role);

		User user = new User();
		user.setEmail("nithin@demo.com");
		user.setEmployee(employee);

		when(userRepository.findByEmail("nithin@demo.com")).thenReturn(Optional.of(user));
		when(jwtService.generateToken("nithin@demo.com")).thenReturn("jwt-token");

		LoginResponse response = authService.login(loginRequest);

		assertEquals("nithin@demo.com", response.getEmail());
		assertEquals("Nithin", response.getEmployeeName());
		assertEquals("jwt-token", response.getToken());
		verify(authenticationManager).authenticate(any());
	}
}
