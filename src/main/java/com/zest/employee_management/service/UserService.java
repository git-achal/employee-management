package com.zest.employee_management.service;

import com.zest.employee_management.dto.LoginRequest;
import com.zest.employee_management.dto.RegisterRequest;

public interface UserService {

    String registerUser(RegisterRequest request);
    String loginUser(LoginRequest request);
}
