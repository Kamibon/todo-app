package com.taskapp.taskapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "todos")
public class Todo implements Serializable{

 public enum Status {
    INCOMPLETE, COMPLETED, EXPIRED
 }

 public enum Priority {
    LOW, MEDIUM, HIGH
 }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotEmpty
    String title;

    String description;

    LocalDate expirationDate;

    Status status;

    Priority priority;


}
