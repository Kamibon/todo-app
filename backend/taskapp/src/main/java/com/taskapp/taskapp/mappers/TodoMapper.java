package com.taskapp.taskapp.mappers;

import org.mapstruct.Mapper;

import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.models.TodoDTO;

@Mapper(componentModel = "spring")
public interface TodoMapper {

    public static TodoDTO toDto(Todo todo){
        TodoDTO dto = new TodoDTO();
        dto.setId(todo.getId());
        dto.setTitle(todo.getTitle());
        dto.setDescription(todo.getDescription());
        dto.setExpirationDate(todo.getExpirationDate());
        dto.setStatus(todo.getStatus());
        return dto;
        
    };

}