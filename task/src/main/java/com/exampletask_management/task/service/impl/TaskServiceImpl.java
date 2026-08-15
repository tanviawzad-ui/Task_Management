package com.exampletask_management.task.service.impl;

import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.Task;
import com.exampletask_management.task.Entity.User;
import com.exampletask_management.task.Entity.priority;
import com.exampletask_management.task.dto.TaskRequestDto;
import com.exampletask_management.task.dto.TaskResponseDto;
import com.exampletask_management.task.dto.UserResponseDto;
import com.exampletask_management.task.exception.ResourceNotFoundException;
import com.exampletask_management.task.repository.TaskRepository;
import com.exampletask_management.task.repository.UserRepository;
import com.exampletask_management.task.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {



    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TaskResponseDto createdTask(Long userid, TaskRequestDto requestDto) {

        User user = userRepository.findById(userid).orElseThrow(() ->
                new ResourceNotFoundException("User not found with id: " + userid));

        Task task = new Task();
        task.setTitle(requestDto.getTitle());
        task.setDescription(requestDto.getDescription());
        task.setStatus(requestDto.getStatus());
        task.setPriority(requestDto.getPriority());
        task.setDuedate(requestDto.getDuedate());

        task.setUser(user);

        Task Saveuser = taskRepository.save(task);
        return mapToResponseDto(Saveuser);

    }

    @Override
    public List<TaskResponseDto> getAlltask() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();

    }

    @Override
    public TaskResponseDto getTaskById(Long id) {

        Task task = taskRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("User not found with id: " + id));
        return mapToResponseDto(task);

    }

    @Override
    public TaskResponseDto UpdateTaskById(Long id, TaskRequestDto requestDto) {
        Task existingTask = taskRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("User not found with id: " + id));

        existingTask.setTitle(requestDto.getTitle());
        existingTask.setDescription(requestDto.getDescription());
        existingTask.setStatus(requestDto.getStatus());
        existingTask.setPriority(requestDto.getPriority());
        existingTask.setDuedate(requestDto.getDuedate());

        Task update = taskRepository.save(existingTask);

        return mapToResponseDto(update);
    }

    @Override
    public void deleteTask(Long id) {
        Task existingTask = taskRepository.findById(id).get();

       taskRepository.delete(existingTask);

       return;
    }

    @Override
    public List<TaskResponseDto> getTaskByStatus(Status status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public List<TaskResponseDto> getTaskByPriority( priority priority) {
      return   taskRepository.findByPriority(priority)
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    private TaskResponseDto mapToResponseDto(Task task) {

        TaskResponseDto dto = new TaskResponseDto();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());
        dto.setDuedate(task.getDuedate());

        dto.setUserId(task.getUser().getId());
        dto.setUsername(task.getUser().getName());

        return dto;
    }}


