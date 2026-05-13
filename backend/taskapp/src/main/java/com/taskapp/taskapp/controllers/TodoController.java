package com.taskapp.taskapp.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskapp.taskapp.mappers.TodoMapper;
import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.models.TodoDTO;
import com.taskapp.taskapp.services.TodoService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {

    TodoService todoService;
    TodoMapper todoMapper;

    @GetMapping
    public List<TodoDTO> findAllTodos() {
        return todoService.findAllTodos().stream()
                .map(todoMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public TodoDTO findTodoById(@PathVariable Long id) {
        return todoMapper.toDto(todoService.findTodoById(id));
    }

    @PostMapping
    public ResponseEntity<TodoDTO> createTodo(@RequestBody Todo todo) {
        try {
            Todo created = todoService.createTodo(todo);
            return ResponseEntity.status(201).body(todoMapper.toDto(created));
        } catch (Exception e) {
            return ResponseEntity.status(400).build();
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoDTO> updateTodo(@PathVariable Long id, @RequestBody Todo todo) {

        try {
            Todo updated = todoService.updateTodo(id, todo);
            return ResponseEntity.ok(todoMapper.toDto(updated));
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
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
