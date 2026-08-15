package com.exampletask_management.task.service;

import com.exampletask_management.task.dto.LoginRequestDto;
import com.exampletask_management.task.dto.LoginResponseDto;

public interface AuthService {
    LoginResponseDto login (LoginRequestDto requestDto);
}
