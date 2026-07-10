package com.exampletask_management.task.service.impl;

import com.exampletask_management.task.Entity.User;
import com.exampletask_management.task.repository.UserRepository;
import com.exampletask_management.task.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getallUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUserByid(Long id) {
        return userRepository.findById(id).get();
    }

    @Override
    public User updateUserByid(Long id, User user) {
        User existingUser = getUserByid(id);

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {

        User existingUser = getUserByid(id);

        userRepository.delete(existingUser);

    }
}
