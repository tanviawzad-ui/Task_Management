package com.exampletask_management.task.service;

import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.Task;
import com.exampletask_management.task.Entity.priority;

import java.util.List;

public interface TaskService {

    Task createdTask(Long userid,Task task);

    List<Task> getAlltask();

    Task getTaskById(Long id);

    Task UpdateTaskById(Long id,Task task);

    void deleteTask(Long id);

    List<Task> getTaskByStatus(Status status);

    List<Task> getTaskByPriority( priority priority);

}
