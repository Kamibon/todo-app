package com.taskapp.taskapp.models;

import java.time.LocalDate;

import com.taskapp.taskapp.models.Todo.Priority;
import com.taskapp.taskapp.models.Todo.Status;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateTodoRequest {
    @NotEmpty
    String title;

    String description;

    LocalDate expirationDate;

    Status status;

    Priority priority;
}
