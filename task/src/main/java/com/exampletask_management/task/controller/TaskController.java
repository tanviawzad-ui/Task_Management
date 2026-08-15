package com.exampletask_management.task.controller;


import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.Task;
import com.exampletask_management.task.Entity.priority;
import com.exampletask_management.task.dto.TaskRequestDto;
import com.exampletask_management.task.dto.TaskResponseDto;
import com.exampletask_management.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
public class TaskController {
    private final TaskService taskService;


    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/{userid}")
    public ResponseEntity<TaskResponseDto> createdTask(@PathVariable Long userid,@Valid @RequestBody TaskRequestDto requestDto){

        TaskResponseDto savedTask =taskService.createdTask(userid,requestDto);

         return new ResponseEntity<TaskResponseDto>(savedTask,HttpStatus.CREATED) ;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTask() {
        return ResponseEntity.ok(taskService.getAlltask());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskUsedById(@PathVariable Long id){
        TaskResponseDto tasks =taskService.getTaskById(id);
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTaskById(@PathVariable Long id,@Valid @RequestBody TaskRequestDto requestDto){
        TaskResponseDto userUpdate = taskService.UpdateTaskById(id,requestDto);
        return ResponseEntity.ok(userUpdate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.ok("Data Delete SuccessFully");
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskResponseDto>>  getTaskByStatus(@PathVariable Status status){

        List<TaskResponseDto> taskStatus = taskService.getTaskByStatus(status);
        return  ResponseEntity.ok(taskStatus);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<TaskResponseDto>> getTaskByPriority(@PathVariable priority priority){

        List<TaskResponseDto> taskPriority = taskService.getTaskByPriority(priority);
        return ResponseEntity.ok(taskPriority);
    }

}
