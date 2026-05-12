package com.aihiringplatform.user.service;

import com.aihiringplatform.user.dto.AuthResponse;
import com.aihiringplatform.user.dto.LoginRequest;
import com.aihiringplatform.user.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
