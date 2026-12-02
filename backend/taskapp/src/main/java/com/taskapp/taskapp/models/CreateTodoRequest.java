package com.taskapp.taskapp.models;

import java.time.LocalDate;

import com.taskapp.taskapp.models.Todo.Priority;
import com.taskapp.taskapp.models.Todo.Status;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor 
public class CreateTodoRequest {
    @NotEmpty(message = "Title cannot be empty")
    String title;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    String description;

    LocalDate expirationDate;

    Status status;

    @NotNull(message = "Priority is required")

    Priority priority;
}
