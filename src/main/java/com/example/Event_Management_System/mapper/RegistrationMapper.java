package com.example.Event_Management_System.mapper;

import com.example.Event_Management_System.dto.RegistrationDto;
import com.example.Event_Management_System.model.Registration;

public class RegistrationMapper {

    public static RegistrationDto toDto(Registration registration) {

        RegistrationDto dto = new RegistrationDto();

        dto.setUserId(registration.getUser().getId());
        dto.setEventId(registration.getEvent().getId());

        return dto;
    }
}