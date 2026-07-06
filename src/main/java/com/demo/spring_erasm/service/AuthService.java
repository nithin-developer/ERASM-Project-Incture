package com.demo.spring_erasm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.demo.spring_erasm.dto.auth.LoginRequest;
import com.demo.spring_erasm.dto.auth.LoginResponse;
import com.demo.spring_erasm.dto.auth.RegisterRequest;
import com.demo.spring_erasm.dto.auth.RegisterResponse;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Role;
import com.demo.spring_erasm.entity.User;
import com.demo.spring_erasm.exception.EmployeeAlreadyExistsException;
import com.demo.spring_erasm.exception.RoleNotFoundException;
import com.demo.spring_erasm.exception.UserAlreadyExistsException;
import com.demo.spring_erasm.exception.UserNotFoundException;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.RoleRepository;
import com.demo.spring_erasm.repository.UserRepository;
import com.demo.spring_erasm.security.JwtService;

@Service
public class AuthService {

	private static final Logger log = LoggerFactory.getLogger(AuthService.class);

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtService jwtService;

	public RegisterResponse register(RegisterRequest request) {

		if (userRepository.existsByEmail(request.getEmail())) {
			throw new UserAlreadyExistsException("Email already exists.");
		}

		if (employeeRepository.existsByEmployeeCode(request.getEmployeeCode())) {
			throw new EmployeeAlreadyExistsException("Employee code already exists.");
		}

		Role role = roleRepository.findByRoleName(request.getRoleName())
				.orElseThrow(() -> new RoleNotFoundException("Role '" + request.getRoleName() + "' not found."));

		Employee employee = new Employee();

		employee.setEmployeeName(request.getEmployeeName());
		employee.setEmployeeCode(request.getEmployeeCode());
		employee.setEmail(request.getEmail());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());
		employee.setPhoneNumber(request.getPhoneNumber());
		employee.setRole(role);

		employeeRepository.save(employee);

		User user = new User();

		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setIsActive(true);
		user.setEmployee(employee);

		userRepository.save(user);

		RegisterResponse registerResponse = new RegisterResponse();

		registerResponse.setUserId(user.getUserId());
		registerResponse.setEmail(user.getEmail());
		registerResponse.setEmployeeCode(user.getEmployee().getEmployeeCode());
		registerResponse.setEmployeeName(user.getEmployee().getEmployeeName());
		registerResponse.setRole(user.getEmployee().getRole());

		return registerResponse;

	}

	public LoginResponse login(LoginRequest loginRequest) {

		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

		User user = userRepository.findByEmail(loginRequest.getEmail())
				.orElseThrow(() -> new UserNotFoundException("User not found."));

		String token = jwtService.generateToken(user.getEmail());
		LoginResponse response = new LoginResponse();

		response.setEmail(user.getEmail());
		response.setEmployeeName(user.getEmployee().getEmployeeName());
		response.setRole(user.getEmployee().getRole());
		response.setToken(token);

		log.info("User successfully logged in: {}", loginRequest.getEmail());

		return response;

	}
}
