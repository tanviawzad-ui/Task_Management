package com.exampletask_management.task.service;

import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.Task;
import com.exampletask_management.task.Entity.priority;
import com.exampletask_management.task.dto.TaskRequestDto;
import com.exampletask_management.task.dto.TaskResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TaskService {

    TaskResponseDto createdTask(Long userid, TaskRequestDto requestDto);

    List<TaskResponseDto> getAlltask();

    TaskResponseDto getTaskById(Long id);

    TaskResponseDto UpdateTaskById(Long id,TaskRequestDto requestDto);

    void deleteTask(Long id);

    List<TaskResponseDto> getTaskByStatus(Status status);

    List<TaskResponseDto> getTaskByPriority( priority priority);



}
