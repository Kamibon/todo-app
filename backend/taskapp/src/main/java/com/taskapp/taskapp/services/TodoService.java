package com.taskapp.taskapp.services;

import java.util.List;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.repositories.TodoRepository;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
@Validated
public class TodoService {

    TodoRepository todoRepository;

    private final CacheManager cacheManager;

    @CacheEvict(value = "todos", key = "'all'")
    public Todo createTodo(@Valid Todo request) {
        try {
            Todo created = todoRepository.saveAndFlush(request);
            return created;
        } catch (Exception e) {
            throw e;
        }
    }

    @Cacheable(value = "todos", key = "'all'")
    public List<Todo> findAllTodos() {
        return todoRepository.findAll();
    }

    @Cacheable("todos")
    public Todo findTodoById(Long id) {
        try {
            return todoRepository.findById(id).orElseThrow();
        } catch (Exception e) {
            throw e;
        }
    }

    @CacheEvict(value = "todos", allEntries = true)
    public Todo updateTodo(Long id, @Valid Todo todo) {

        Todo todoToEdit = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
        todoToEdit.setTitle(todo.getTitle());
        todoToEdit.setDescription(todo.getDescription());
        todoToEdit.setStatus(todo.getStatus());

        return todoRepository.save(todoToEdit);

    }

    public void deleteTodo(Long id) {
        try {
            Boolean exists = todoRepository.existsById(id);
            if (!exists) {
                throw new Error("Todo not found");
            }
            todoRepository.deleteById(id);
            cacheManager.getCache("todos").evict(id);
            cacheManager.getCache("todos").evict("all");
        } catch (Exception e) {
            throw e;
        }
    }
}
