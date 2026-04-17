package com.java.kg.auth.service;

import com.java.kg.auth.dto.LoginRequest;
import com.java.kg.auth.dto.LoginResponse;
import com.java.kg.auth.dto.RegisterRequest;

public interface AuthService {

    String registers(RegisterRequest req);

    LoginResponse logins(LoginRequest req);
}