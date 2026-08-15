package com.exampletask_management.task.dto;


import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.priority;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDto {

    private Long id;
    private String title;
    private String description;
    private LocalDate duedate;
    private Status status;
    private priority priority;

    private Long userId;
    private String Username;
}

