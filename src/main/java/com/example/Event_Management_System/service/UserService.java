package com.example.Event_Management_System.service;

import java.util.List;

import com.example.Event_Management_System.dto.UserDto;
import com.example.Event_Management_System.model.User;

public interface UserService {

    User createUser(UserDto userDto);

    User getUserById(Long id);

    List<User> getAllUsers();
}