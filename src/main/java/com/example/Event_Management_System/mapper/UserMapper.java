package com.example.Event_Management_System.mapper;

import com.example.Event_Management_System.dto.UserDto;
import com.example.Event_Management_System.model.User;

public class UserMapper {

    public static User toEntity(UserDto dto) {

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        return user;
    }

    public static UserDto toDto(User user) {

        UserDto dto = new UserDto();

        dto.setName(user.getName());
        dto.setEmail(user.getEmail());

        return dto;
    }
}
    