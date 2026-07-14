package com.zest.employee_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zest.employee_management.dto.LoginRequest;
import com.zest.employee_management.dto.RegisterRequest;
import com.zest.employee_management.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private UserService userService;

	// Register the user
	@PostMapping("/register")
	public String registerUser(@RequestBody RegisterRequest request) {

		return userService.registerUser(request);
	}

	// Login the user
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request) {

		return userService.loginUser(request);
	}
}
