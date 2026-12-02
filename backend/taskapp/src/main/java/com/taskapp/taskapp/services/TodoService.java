
package com.taskapp.taskapp.services;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.taskapp.taskapp.mappers.TodoMapper;
import com.taskapp.taskapp.models.CreateTodoRequest;
import com.taskapp.taskapp.models.UpdateTodoRequest;
import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.models.TodoDTO;
import com.taskapp.taskapp.repositories.TodoRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Validated
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository todoRepository;

    @CacheEvict(value = "todos", allEntries = true)
    @Transactional
    public TodoDTO createTodo(@Valid CreateTodoRequest request) {

        Todo todo = Todo.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .expirationDate(request.getExpirationDate())
                .status(request.getStatus())
                .priority(request.getPriority())
                .build();

        Todo created = todoRepository.save(todo);

        return TodoMapper.toDto(created);
    }

    @Cacheable(value = "todos", key = "'all'")
    public List<TodoDTO> findAllTodos() {

        return todoRepository.findAll()
                .stream()
                .map(TodoMapper::toDto)
                .toList();
    }

    @Cacheable(value = "todos", key = "#id")
    public TodoDTO findTodoById(Long id) {

        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Todo not found"));

        return TodoMapper.toDto(todo);
    }

    @CacheEvict(value = "todos", allEntries = true)
    @Transactional
    public TodoDTO updateTodo(Long id, @Valid UpdateTodoRequest request) {

        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Todo not found"));

        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setStatus(request.getStatus());

        Todo updated = todoRepository.save(todo);

        return TodoMapper.toDto(updated);
    }

    @CacheEvict(value = "todos", allEntries = true)
    @Transactional
    public void deleteTodo(Long id) {

        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Todo not found"));

        todoRepository.delete(todo);
    }
}
