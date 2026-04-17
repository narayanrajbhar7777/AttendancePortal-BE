package com.java.kg.auth.controller;

import com.java.kg.auth.dto.LoginRequest;
import com.java.kg.auth.dto.RegisterRequest;
import com.java.kg.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registers(@RequestBody RegisterRequest req) {
        return ResponseEntity.ok(Map.of("message", authService.registers(req)));
    }

    @PostMapping("/login")
    public ResponseEntity<?> logins(@RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.logins(req));
    }
}