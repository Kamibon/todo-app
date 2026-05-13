package com.taskapp.taskapp.mappers;

import org.mapstruct.Mapper;

import com.taskapp.taskapp.models.Todo;
import com.taskapp.taskapp.models.TodoDTO;

@Mapper(componentModel = "spring")
public interface TodoMapper {

    TodoDTO toDto(Todo todo);

}