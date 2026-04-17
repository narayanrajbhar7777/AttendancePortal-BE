package com.java.kg.auth.service.impl;

import com.java.kg.auth.dto.UserEntity;
import com.java.kg.auth.dto.LoginRequest;
import com.java.kg.auth.dto.LoginResponse;
import com.java.kg.auth.dto.RegisterRequest;
import com.java.kg.auth.service.AuthService;
import com.java.kg.employees.entity.Employees;
import com.java.kg.users.entity.Users;
import com.java.kg.employees.repository.EmployeeRepository;
import com.java.kg.users.repository.UsersRepository;
import com.java.kg.config.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsersRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public String registers(RegisterRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new RuntimeException("Username already taken");
        }

        Users user = Users.builder()
                .username(req.getUsername())
                .mobileNo(req.getMobileNo())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(req.getRole())
                .build();

        Users savedUser = userRepository.save(user);

        Employees emp = Employees.builder()
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .department(req.getDepartment())
                .user(savedUser).build();
        employeeRepository.save(emp);

        return "Registration Successful";
    }

    public LoginResponse logins(LoginRequest req) {
        Users user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        UserEntity userEntity = UserEntity.builder()
                .id(user.getId())
                .username(user.getUsername())
                .mobileNo(user.getMobileNo())
                .role(user.getRole()).build();
        return getLoginResponse(user.getUsername(), user.getRole(), userEntity);
    }

    private LoginResponse getLoginResponse(String username, String role, UserEntity user) {
        try {
            String token = jwtUtil.generateToken(username, role);
            return LoginResponse.builder()
                    .userId(user.getId())
                    .token(token)
                    .username(username)
                    .role(role).build();
        } catch (Exception e) {
            throw new RuntimeException("ERROR " + e.getMessage());
        }
    }
}