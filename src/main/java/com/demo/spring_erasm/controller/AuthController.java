package com.demo.spring_erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.RegisterRequest;
import com.demo.spring_erasm.service.AuthService;
import com.demo.spring_erasm.utils.ApiResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public ApiResponse<String> register(@RequestBody RegisterRequest registerRequest){
		return authService.register(registerRequest);
	}
}
