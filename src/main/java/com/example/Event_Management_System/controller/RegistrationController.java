package com.example.Event_Management_System.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Event_Management_System.dto.RegistrationDto;
import com.example.Event_Management_System.model.Registration;
import com.example.Event_Management_System.service.RegistrationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    // Register User To Event
    @PostMapping
    public ResponseEntity<Registration> registerUser(@Valid @RequestBody RegistrationDto dto) {
        Registration registration =registrationService.registerUser(dto);
        return ResponseEntity.ok(registration);
    }

    // Get Registration By Id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getRegistrationById(@PathVariable Long id) {
        return ResponseEntity.ok(registrationService.getRegistrationById(id));
    }

    // Get All Registrations
    @GetMapping
    public ResponseEntity<Object> getAllRegistrations() {
        return ResponseEntity.ok(registrationService.getAllRegistrations());
    }

    // Get Registrations By Event Id
    @GetMapping("/event/{eventId}")
    public ResponseEntity<Object> getRegistrationsByEvent(@PathVariable Long eventId) { 
        return ResponseEntity.ok(registrationService.getRegistrationsByEvent(eventId));
    }
}