package com.exampletask_management.task.controller;

import com.exampletask_management.task.dto.LoginRequestDto;
import com.exampletask_management.task.dto.LoginResponseDto;
import com.exampletask_management.task.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponseDto login (@Valid @RequestBody LoginRequestDto requestDto){

        return authService.login(requestDto);
    }
}
