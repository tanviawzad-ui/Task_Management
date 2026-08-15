package com.exampletask_management.task.service;

import com.exampletask_management.task.Entity.User;
import com.exampletask_management.task.dto.UserRequestDto;
import com.exampletask_management.task.dto.UserResponseDto;

import java.util.List;

public interface UserService {
    UserResponseDto registerUser(UserRequestDto requestDto);

    List<UserResponseDto> getAllUser();

    UserResponseDto getUserById(Long id);

    UserResponseDto  updateUserByid(Long id,UserRequestDto requestDto);

    void deleteUser(Long id);

}



