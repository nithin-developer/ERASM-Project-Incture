package com.demo.spring_erasm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.RegisterRequest;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.entity.Role;
import com.demo.spring_erasm.entity.User;
import com.demo.spring_erasm.exception.EmployeeAlreadyExistsException;
import com.demo.spring_erasm.exception.RoleNotFoundException;
import com.demo.spring_erasm.exception.UserAlreadyExistsException;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.repository.RoleRepository;
import com.demo.spring_erasm.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public User register(RegisterRequest request) {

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

		return user;

	}
}
