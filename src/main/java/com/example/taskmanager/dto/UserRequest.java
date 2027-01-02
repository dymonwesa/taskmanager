package com.example.taskmanager.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank(message = "Username cannot be empty")
        @Size(min = 3, max = 50, message = "Username must contain between 3 and 50 characters")
        String username,

        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Email must have a valid format")
        @Size(max = 100, message = "Email cannot exceed 100 characters")
        String email

) {
}