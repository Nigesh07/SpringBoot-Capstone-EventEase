package com.example.Event_Management_System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Event_Management_System.model.Registration;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {

    List<Registration> findByEvent_Id(Long eventId);

    List<Registration> findByUser_Id(Long userId);

    public List<Registration> findByEventId(Long eventId);
}