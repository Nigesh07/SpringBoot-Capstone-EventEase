package com.example.Event_Management_System.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Event_Management_System.dto.RegistrationDto;
import com.example.Event_Management_System.model.Event;
import com.example.Event_Management_System.model.Registration;
import com.example.Event_Management_System.model.User;
import com.example.Event_Management_System.repository.EventRepository;
import com.example.Event_Management_System.repository.RegistrationRepository;
import com.example.Event_Management_System.repository.UserRepository;

@Service
public class RegistrationServiceImp implements RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    @Override
    public Registration registerUser(RegistrationDto registrationDto) {
        User user = userRepository.findById(registrationDto.getUserId()).orElseThrow(() ->new RuntimeException("User not found"));

        Event event = eventRepository.findById(registrationDto.getEventId()).orElseThrow(() ->new RuntimeException("Event not found"));

        Registration registration = new Registration();

        registration.setUser(user);
        registration.setEvent(event);
        registration.setRegistrationDate(LocalDate.now());

        return registrationRepository.save(registration);
    }

    @Override
    public Registration getRegistrationById(Long id) {
        return registrationRepository.findById(id).orElseThrow(() ->new RuntimeException("Registration not found"));
    }

    @Override
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    @Override
    public List<Registration> getRegistrationsByEvent(Long eventId) {
         return registrationRepository.findByEvent_Id(eventId);
    }

    @Override
    public List<Registration> getRegistrationsByUserId(Long userId) {

        return registrationRepository.findByUser_Id(userId);
    }
}