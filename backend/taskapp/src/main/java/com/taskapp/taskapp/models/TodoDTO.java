package com.taskapp.taskapp.models;

import java.time.LocalDate;

import com.taskapp.taskapp.models.Todo.Priority;
import com.taskapp.taskapp.models.Todo.Status;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoDTO {

    Long id;

    String title;

    String description;

    LocalDate expirationDate;

    Status status;

    Priority priority;
}
