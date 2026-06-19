package com.example.Event_Management_System.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Event_Management_System.dto.RegistrationDto;
import com.example.Event_Management_System.dto.UserDto;
import com.example.Event_Management_System.model.Event;
import com.example.Event_Management_System.model.Registration;
import com.example.Event_Management_System.model.User;
import com.example.Event_Management_System.repository.EventRepository;
import com.example.Event_Management_System.repository.RegistrationRepository;
import com.example.Event_Management_System.repository.UserRepository;
import com.example.Event_Management_System.service.RegistrationService;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(UserDto userDto) {
        User user = new User();

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());

        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() ->new RuntimeException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

}