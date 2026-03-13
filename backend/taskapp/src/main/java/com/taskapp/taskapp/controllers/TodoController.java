package com.taskapp.taskapp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.services.TodoService;
import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@AllArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {

    TodoService todoService;

    @GetMapping
    public List<Todo> findAllTodos() {
        return todoService.findAllTodos();
    }

    @GetMapping("/{id}")
    public Todo findTodoById(@PathVariable Long id) {
        return todoService.findTodoById(id);
    }

    @PostMapping
    public ResponseEntity<String> createTodo(@RequestBody Todo todo) {
        try {
            Todo created = todoService.createTodo(todo);
            return ResponseEntity.status(201).body(created.toString());
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Could not create todo");
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTodo(@PathVariable Long id) {
        try {
            todoService.deleteTodo(id);
            return ResponseEntity.ok("Todo deleted!");
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Could not delete todo:" + e.getMessage());
        }
    }

}
