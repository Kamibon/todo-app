package com.taskapp.taskapp.repositories;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.taskapp.taskapp.models.Todo;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    @Modifying
    @Query("UPDATE Todo t SET t.status = 'EXPIRED' WHERE t.status != 'COMPLETED' AND t.dueDate < :now")
    int markExpiredTodos(@Param("now") LocalDateTime now);
}
