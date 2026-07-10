package com.exampletask_management.task.service.impl;

import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.Task;
import com.exampletask_management.task.Entity.User;
import com.exampletask_management.task.Entity.priority;
import com.exampletask_management.task.repository.TaskRepository;
import com.exampletask_management.task.repository.UserRepository;
import com.exampletask_management.task.service.TaskService;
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
    public Task createdTask( Long userid,Task task) {
        User user = userRepository.findById(userid).get();
        task.setUser(user);
                return taskRepository.save(task);
    }

    @Override
    public List<Task> getAlltask() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).get();
    }

    @Override
    public Task UpdateTaskById(Long id, Task task) {
        Task existingTask = getTaskById(id);

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setPriority(task.getPriority());
        existingTask.setDuedate(task.getDuedate());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long id) {
        Task existingTask = getTaskById(id);

        taskRepository.delete(existingTask);
    }

    @Override
    public List<Task> getTaskByStatus(Status status) {
        return taskRepository.findByStatus(status);
    }

    @Override
    public List<Task> getTaskByPriority( priority priority) {
        return taskRepository.findByPriority(priority);
    }
}
