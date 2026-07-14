package com.zest.employee_management.service;

import com.zest.employee_management.dto.LoginRequest;
import com.zest.employee_management.dto.RegisterRequest;

// Business operations for user registration and authentication.
public interface UserService {

	// Registers a new user.
	String registerUser(RegisterRequest request);

	// Authenticate a user and returns a JWT token.
	String loginUser(LoginRequest request);
}
