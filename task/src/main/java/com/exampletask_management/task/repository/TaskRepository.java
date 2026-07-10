package com.exampletask_management.task.repository;

import com.exampletask_management.task.Entity.Status;
import com.exampletask_management.task.Entity.Task;
import com.exampletask_management.task.Entity.priority;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByStatus(Status status);
    List<Task> findByPriority(priority priority);
}
