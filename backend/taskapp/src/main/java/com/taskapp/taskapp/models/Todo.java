package com.taskapp.taskapp.models;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "todos")
public class Todo extends BaseEntity implements Serializable{

 public enum Status {
    INCOMPLETE, COMPLETED, EXPIRED
 }

 public enum Priority {
    LOW, MEDIUM, HIGH
 }

    @NotEmpty
    String title;

    String description;

    LocalDate expirationDate;

    @Enumerated(EnumType.STRING)
    Status status;

    @Enumerated(EnumType.STRING)
    Priority priority;


}
