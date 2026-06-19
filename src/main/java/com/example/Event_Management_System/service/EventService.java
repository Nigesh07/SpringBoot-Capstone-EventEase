package com.example.Event_Management_System.service;

import java.util.List;

import com.example.Event_Management_System.dto.EventDto;
import com.example.Event_Management_System.model.Event;

public interface EventService {

    Event createEvent(EventDto eventDto);

    Event getEventById(Long id);

    List<Event> getAllEvents();

    Event updateEvent(Long id, EventDto eventDto);

    void deleteEvent(Long id);
}