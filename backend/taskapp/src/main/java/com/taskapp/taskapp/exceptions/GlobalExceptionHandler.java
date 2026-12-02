package com.taskapp.taskapp.exceptions;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.persistence.EntityNotFoundException;

@ControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler 
    public String handleIllegalArgumentException(IllegalArgumentException e) {
        return e.getMessage();
    }
     
    @ExceptionHandler 
    public String handleEntityNotFoundException(EntityNotFoundException e) {
        return e.getMessage();
    }

    @ExceptionHandler 
    public String handleException(Exception e) {
        return e.getMessage();
    }
}
