package com.example.taskmanager.dto;

public record UserResponse(
        Long id,
        String username,
        String email
) {
}