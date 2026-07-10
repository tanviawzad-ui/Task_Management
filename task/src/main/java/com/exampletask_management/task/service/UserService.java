package com.exampletask_management.task.service;

import com.exampletask_management.task.Entity.User;

import java.util.List;

public interface UserService {
    User registerUser(User user);

    List<User> getallUser();

    User getUserByid(Long id);

    User  updateUserByid(Long id,User user);

    void deleteUser(Long id);

}



