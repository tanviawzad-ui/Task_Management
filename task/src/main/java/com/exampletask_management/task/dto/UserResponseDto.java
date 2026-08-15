package com.exampletask_management.task.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String password;

}
