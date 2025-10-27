package com.todolist.Dto;

import com.todolist.Entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ToDoDto {
    private Long id;
    private String task;
    private Boolean completed;
    private String user;
}