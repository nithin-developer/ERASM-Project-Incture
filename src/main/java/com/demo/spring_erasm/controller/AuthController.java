package com.demo.spring_erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.RegisterRequest;
import com.demo.spring_erasm.dto.RegisterResponse;
import com.demo.spring_erasm.entity.User;
import com.demo.spring_erasm.service.AuthService;
import com.demo.spring_erasm.utils.ApiResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<RegisterResponse>> register(@RequestBody RegisterRequest registerRequest) {

		User user = authService.register(registerRequest);

		RegisterResponse registerResponse = new RegisterResponse();

		registerResponse.setUserId(user.getUserId());
		registerResponse.setEmail(user.getEmail());
		registerResponse.setEmployeeCode(user.getEmployee().getEmployeeCode());
		registerResponse.setEmployeeName(user.getEmployee().getEmployeeName());
		registerResponse.setRole(user.getEmployee().getRole());

		ApiResponse<RegisterResponse> response = new ApiResponse<>(true, "User registered successfully.",
				registerResponse);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
}
