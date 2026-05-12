package com.taskapp.taskapp;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.repositories.TodoRepository;
import com.taskapp.taskapp.services.TodoService;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    private Todo todo;

    @BeforeEach
    void setUp() {
        todo = new Todo();
        todo.setId(1L);
        todo.setTitle("Test Todo");
        todo.setDescription("Test Description");
        todo.setStatus(Todo.Status.INCOMPLETE);
        todo.setPriority(Todo.Priority.MEDIUM);
    }

    @Test
    @DisplayName("should create todo")
    void createTodo() {
        when(todoRepository.save(any(Todo.class))).thenReturn(todo);

        Todo createdTodo = todoService.createTodo(todo);

        assertNotNull(createdTodo);
        assertEquals(todo.getTitle(), createdTodo.getTitle());
        verify(todoRepository, times(1)).save(any(Todo.class));
    }

    @Test
    @DisplayName("should return list of todos")
    void findAllTodos() {
        when(todoRepository.findAll()).thenReturn(List.of(todo));

        List<Todo> todos = todoService.findAllTodos();

        assertNotNull(todos);
        assertFalse(todos.isEmpty());
        assertEquals(1, todos.size());
        verify(todoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("should return todo")
    void findTodoById() {
        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));

        Todo foundTodo = todoService.findTodoById(1L);

        assertNotNull(foundTodo);
        assertEquals(todo.getId(), foundTodo.getId());
        assertEquals(todo.getTitle(), foundTodo.getTitle());
        verify(todoRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("should throw exception when todo not found")
    void findTodoByIdWithException() {
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> todoService.findTodoById(1L));
        verify(todoRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("should delete todo")
    void deleteTodo() {
        when(todoRepository.existsById(1L)).thenReturn(true);

        todoService.deleteTodo(1L);

        verify(todoRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("should throw error when todo not found")
    void deleteTodoWithError() {
        when(todoRepository.existsById(1L)).thenReturn(false);

        assertThrows(Error.class, () -> todoService.deleteTodo(1L));
        verify(todoRepository, times(0)).deleteById(1L);
    }
}