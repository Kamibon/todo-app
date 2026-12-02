
package com.taskapp.taskapp;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.taskapp.taskapp.models.CreateTodoRequest;
import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.models.TodoDTO;
import com.taskapp.taskapp.models.UpdateTodoRequest;
import com.taskapp.taskapp.repositories.TodoRepository;
import com.taskapp.taskapp.services.TodoService;

import jakarta.persistence.EntityNotFoundException;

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
    @DisplayName("Should create todo")
    void createTodo() {

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Test Todo");
        request.setDescription("Test Description");
        request.setStatus(Todo.Status.INCOMPLETE);
        request.setPriority(Todo.Priority.MEDIUM);

        when(todoRepository.save(any(Todo.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        TodoDTO createdTodo = todoService.createTodo(request);

        assertNotNull(createdTodo);
        assertEquals("Test Todo", createdTodo.getTitle());
        assertEquals("Test Description", createdTodo.getDescription());

        verify(todoRepository).save(any(Todo.class));
    }

    @Test
    @DisplayName("Should return list of todos")
    void findAllTodos() {

        when(todoRepository.findAll()).thenReturn(List.of(todo));

        List<TodoDTO> todos = todoService.findAllTodos();

        assertNotNull(todos);
        assertEquals(1, todos.size());
        assertEquals(todo.getId(), todos.get(0).getId());
        assertEquals(todo.getTitle(), todos.get(0).getTitle());

        verify(todoRepository).findAll();
    }

    @Test
    @DisplayName("Should return todo by id")
    void findTodoById() {

        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));

        TodoDTO foundTodo = todoService.findTodoById(1L);

        assertNotNull(foundTodo);
        assertEquals(todo.getId(), foundTodo.getId());
        assertEquals(todo.getTitle(), foundTodo.getTitle());

        verify(todoRepository).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when todo is not found")
    void findTodoByIdWithException() {

        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> todoService.findTodoById(1L));

        verify(todoRepository).findById(1L);
    }

    @Test
    @DisplayName("Should update todo")
    void updateTodo() {

        UpdateTodoRequest request = new UpdateTodoRequest();
        request.setTitle("Updated Todo");
        request.setDescription("Updated Description");
        request.setStatus(Todo.Status.COMPLETED);

        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));
        when(todoRepository.save(any(Todo.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TodoDTO updatedTodo = todoService.updateTodo(1L, request);

        assertNotNull(updatedTodo);
        assertEquals("Updated Todo", updatedTodo.getTitle());
        assertEquals("Updated Description", updatedTodo.getDescription());
        assertEquals(Todo.Status.COMPLETED, updatedTodo.getStatus());

        verify(todoRepository).findById(1L);
        verify(todoRepository).save(any(Todo.class));
    }

    @Test
    @DisplayName("Should throw exception when updating a nonexistent todo")
    void updateTodoWithException() {

        UpdateTodoRequest request = new UpdateTodoRequest();
        request.setTitle("Updated Todo");
        request.setDescription("Updated Description");
        request.setStatus(Todo.Status.COMPLETED);

        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> todoService.updateTodo(1L, request));

        verify(todoRepository).findById(1L);
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    @DisplayName("Should delete todo")
    void deleteTodo() {

        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));

        todoService.deleteTodo(1L);

        verify(todoRepository).findById(1L);
        verify(todoRepository).delete(todo);
    }

    @Test
    @DisplayName("Should throw exception when deleting a nonexistent todo")
    void deleteTodoWithException() {

        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> todoService.deleteTodo(1L));

        verify(todoRepository).findById(1L);
        verify(todoRepository, never()).delete(any(Todo.class));
    }
}
