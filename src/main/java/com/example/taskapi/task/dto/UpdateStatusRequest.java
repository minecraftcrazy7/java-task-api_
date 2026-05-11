package com.example.taskapi.task.dto;

import com.example.taskapi.task.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStatusRequest {

    @NotNull(message = "status cannot be null")
    private TaskStatus status;
}
