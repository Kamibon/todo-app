
package com.taskapp.taskapp.controllers;

import java.net.URI;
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

import com.taskapp.taskapp.models.CreateTodoRequest;
import com.taskapp.taskapp.models.TodoDTO;
import com.taskapp.taskapp.models.UpdateTodoRequest;
import com.taskapp.taskapp.services.TodoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    @GetMapping
    public ResponseEntity<List<TodoDTO>> findAllTodos() {

        return ResponseEntity.ok(todoService.findAllTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoDTO> findTodoById(@PathVariable Long id) {

        return ResponseEntity.ok(todoService.findTodoById(id));
    }

    @PostMapping
    public ResponseEntity<TodoDTO> createTodo(
            @Valid @RequestBody CreateTodoRequest request) {

        TodoDTO created = todoService.createTodo(request);

        URI location = URI.create("/api/todos/" + created.getId());

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoDTO> updateTodo(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTodoRequest request) {

        TodoDTO updated = todoService.updateTodo(id, request);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {

        todoService.deleteTodo(id);

        return ResponseEntity.noContent().build();
    }
}
