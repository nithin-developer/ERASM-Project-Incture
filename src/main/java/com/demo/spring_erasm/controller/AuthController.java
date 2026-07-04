package com.demo.spring_erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.auth.LoginRequest;
import com.demo.spring_erasm.dto.auth.LoginResponse;
import com.demo.spring_erasm.dto.auth.RegisterRequest;
import com.demo.spring_erasm.dto.auth.RegisterResponse;
import com.demo.spring_erasm.service.AuthService;
import com.demo.spring_erasm.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<RegisterResponse>> register(@Valid @RequestBody RegisterRequest registerRequest) {

		RegisterResponse registerResponse = authService.register(registerRequest);

		ApiResponse<RegisterResponse> response = new ApiResponse<>(true, "User registered successfully.",
				registerResponse);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {

		LoginResponse loginResponse = authService.login(loginRequest);

		ApiResponse<LoginResponse> response = new ApiResponse<LoginResponse>(true, "User logged in successfully",
				loginResponse);

		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	@PostMapping("/logout")
	public ResponseEntity<ApiResponse<String>> logout() {

		return ResponseEntity.ok(new ApiResponse<>(true, "Logout successful.", null));
	}
}
