package com.exampletask_management.task.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDto {

    @NotBlank(message = "Required email")
    @Email(message ="Invalid email" )
    private String email;

    @NotBlank(message = "Password Required")
    private String password;

}
