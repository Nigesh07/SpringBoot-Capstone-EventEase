package com.example.Event_Management_System.dto;

import jakarta.validation.constraints.NotNull;

public class RegistrationDto {

    @NotNull(message = "User Id is required")
    private Long userId;

    @NotNull(message = "Event Id is required")
    private Long eventId;

    public RegistrationDto() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }
}