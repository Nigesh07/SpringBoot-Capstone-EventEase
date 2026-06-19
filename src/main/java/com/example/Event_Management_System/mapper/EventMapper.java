package com.example.Event_Management_System.mapper;

import com.example.Event_Management_System.dto.EventDto;
import com.example.Event_Management_System.model.Event;

public class EventMapper {

    public static Event toEntity(EventDto dto) {

        Event event = new Event();

        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setLocation(dto.getLocation());

        return event;
    }

    public static EventDto toDto(Event event) {

        EventDto dto = new EventDto();

        dto.setTitle(event.getTitle());
        dto.setDescription(event.getDescription());
        dto.setDate(event.getDate());
        dto.setLocation(event.getLocation());

        return dto;
    }
}