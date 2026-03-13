package com.taskapp.taskapp.services;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.taskapp.taskapp.repositories.TodoRepository;

@Component
public class TodoScheduler {

    private final TodoRepository todoRepository;

    public TodoScheduler(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void updateExpiredTodos() {
        int updated = todoRepository.markExpiredTodos(LocalDateTime.now());
    }
}
