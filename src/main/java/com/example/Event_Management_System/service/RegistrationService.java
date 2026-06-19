package com.example.Event_Management_System.service;

import java.util.List;

import com.example.Event_Management_System.dto.RegistrationDto;
import com.example.Event_Management_System.model.Registration;

public interface RegistrationService {

    Registration registerUser(RegistrationDto registrationDto);

    Registration getRegistrationById(Long id);

    List<Registration> getAllRegistrations();

    List<Registration> getRegistrationsByEvent(Long eventId);

    List<Registration> getRegistrationsByUserId(Long userId);
}