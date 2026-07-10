package com.exampletask_management.task.controller;


import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.Task;
import com.exampletask_management.task.Entity.priority;
import com.exampletask_management.task.service.TaskService;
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
    public ResponseEntity<Task> createdTask(@PathVariable Long userid, @RequestBody Task task){

        Task savedTask =taskService.createdTask(userid,task);

         return new ResponseEntity<Task>(savedTask,HttpStatus.CREATED) ;
    }

    @GetMapping
   public ResponseEntity<List<Task>> getAlltask(){

        List<Task> task = taskService.getAlltask();
        return  ResponseEntity.ok(task);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskUsedById(@PathVariable Long id){
        Task tasks =taskService.getTaskById(id);
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTaskById(@PathVariable Long id,@RequestBody Task task){
        Task userUpdate = taskService.UpdateTaskById(id,task);
        return ResponseEntity.ok(userUpdate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.ok("Data Delete SuccessFully");
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>>  getTaskByStatus(@PathVariable Status status){

        List<Task> taskStatus = taskService.getTaskByStatus(status);
        return  ResponseEntity.ok(taskStatus);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getTaskByPriority(@PathVariable priority priority){

        List<Task> taskPriority = taskService.getTaskByPriority(priority);
        return ResponseEntity.ok(taskPriority);
    }

}
