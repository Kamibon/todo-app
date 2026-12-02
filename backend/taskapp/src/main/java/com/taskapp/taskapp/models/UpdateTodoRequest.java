package com.taskapp.taskapp.models;

import com.taskapp.taskapp.models.Todo.Status;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class UpdateTodoRequest {
      private String title;
      private String description;
      private Status status;
}
