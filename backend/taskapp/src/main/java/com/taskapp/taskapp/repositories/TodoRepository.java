package com.taskapp.taskapp.repositories;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.taskapp.taskapp.models.Todo;

import jakarta.transaction.Transactional;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    @Transactional
    @Modifying
    @Query("""
    UPDATE Todo t
    SET t.status = com.taskapp.taskapp.models.Todo.Status.EXPIRED
    WHERE t.status <> com.taskapp.taskapp.models.Todo.Status.COMPLETED
    AND t.expirationDate < :now
""")
    int markExpiredTodos(@Param("now") LocalDate now);
}
