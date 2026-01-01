package com.example.TaskManager.dto;


import com.example.TaskManager.entity.Task.Status;
import jakarta.validation.constraints.NotBlank;

public record TaskRequestDTO(
        @NotBlank(message = "Title is required")
        String title,
        String description,
        Status status
) {}
