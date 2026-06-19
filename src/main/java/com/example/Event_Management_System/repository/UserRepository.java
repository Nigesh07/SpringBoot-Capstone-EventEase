package com.example.Event_Management_System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Event_Management_System.model.Registration;
import com.example.Event_Management_System.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
