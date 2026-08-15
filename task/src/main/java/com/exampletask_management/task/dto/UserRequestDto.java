package com.exampletask_management.task.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message =  "Invalid formate ")
    @NotBlank(message = "Email is required")
    private String email;

    @Size(min = 6,message = "Password should be min 6 letter")
    @NotBlank(message = "Password is required")
    private String password;
}
