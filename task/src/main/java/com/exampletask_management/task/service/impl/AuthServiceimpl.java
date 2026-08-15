package com.exampletask_management.task.service.impl;

import com.exampletask_management.task.Entity.User;
import com.exampletask_management.task.dto.LoginRequestDto;
import com.exampletask_management.task.dto.LoginResponseDto;
import com.exampletask_management.task.exception.ResourceNotFoundException;
import com.exampletask_management.task.repository.UserRepository;
import com.exampletask_management.task.service.AuthService;
import com.exampletask_management.task.service.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceimpl implements AuthService {
   private final UserRepository userRepository;
   private final PasswordEncoder passwordEncoder;
   private final JwtService jwtService;

    public AuthServiceimpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        User user = userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        boolean isPasswordMatch = passwordEncoder.matches(
                loginRequestDto.getPassword(),
                user.getPassword()
        );

        if (!isPasswordMatch) {
            throw new RuntimeException("Invalid email or password");
        }

        String token =jwtService.generateToken(user.getEmail());
        return new LoginResponseDto(token);
    }
}
