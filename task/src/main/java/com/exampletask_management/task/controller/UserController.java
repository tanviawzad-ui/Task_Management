package com.exampletask_management.task.controller;

import com.exampletask_management.task.Entity.User;
import com.exampletask_management.task.dto.UserRequestDto;
import com.exampletask_management.task.dto.UserResponseDto;
import com.exampletask_management.task.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> registerUser(@Valid @RequestBody UserRequestDto requestDto){
    UserResponseDto saveuser = userService.registerUser(requestDto);
    return new ResponseEntity<UserResponseDto>( saveuser,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUser(){
        List<UserResponseDto> user = userService.getAllUser();

        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id){

        UserResponseDto user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUserById(@PathVariable Long id,@Valid @RequestBody UserRequestDto requestDto){
        UserResponseDto UpdateUser = userService.updateUserByid(id,requestDto);
        return ResponseEntity.ok(UpdateUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok("User deleted successfully.");
    }

}
