package com.todolist.Mapping;

import com.todolist.Dto.ToDoDto;
import com.todolist.Entity.ToDoListEntity;
import com.todolist.Entity.UserEntity;

public class ToDoMapping {

    public static ToDoListEntity toEntity(ToDoDto toDoDto){
        ToDoListEntity todo =new  ToDoListEntity();
        todo.setId(toDoDto.getId());
        todo.setTask(toDoDto.getTask());
        todo.setCompleted(toDoDto.getCompleted());

        return todo;
    }

    public static ToDoDto toDto(ToDoListEntity entity) {
        ToDoDto dto = new ToDoDto();
        dto.setId(entity.getId());
        dto.setTask(entity.getTask());
        dto.setCompleted(entity.getCompleted());


        if (entity.getUser() != null) {
            dto.setUser(entity.getUser().getUsername());
        }

        return dto;
    }
}
