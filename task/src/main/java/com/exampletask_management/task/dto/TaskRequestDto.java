package com.exampletask_management.task.dto;

import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.priority;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDto {

    @NotBlank(message = "Name is required")
    private String title;

    @NotBlank(message = "Name is required")
    private String description;

    @NotBlank(message = "Name is required")
    private LocalDate duedate;

    @NotBlank(message = "Name is required")
    private Status status;

    @NotBlank(message = "Name is required")
    private priority priority;

}
