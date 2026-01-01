package com.example.TaskManager.dto;

import com.example.TaskManager.entity.Task.Status;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        Status status
) {
}
