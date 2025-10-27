package com.todolist.Service;

import com.todolist.Dto.ToDoDto;
import com.todolist.Entity.ToDoListEntity;
import com.todolist.Entity.UserEntity;
import com.todolist.Mapping.ToDoMapping;
import com.todolist.Repository.ToDoListRepository;
import com.todolist.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ToDoService {
    @Autowired private ToDoListRepository repository;
    @Autowired private UserRepository userRepository;

    public ToDoDto addtask(String task, Authentication auth){
        UserEntity user = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        ToDoListEntity todo = ToDoListEntity.builder()
                .task(task)
                .completed(false)
                .user(user)
                .build();

        ToDoListEntity saved = repository.save(todo);
        return ToDoMapping.toDto(saved);
    }
    public List<ToDoDto> getUserTasks(Authentication auth){
        UserEntity user=userRepository.findByUsername(auth.getName())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return repository.findByUser(user)
                .stream()
                .map(ToDoMapping::toDto)
                .toList();

    }

    public ToDoDto markComplete(Long id , Authentication auth){
        ToDoListEntity task=repository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!task.getUser().getUsername().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not allowed to update this task");
        }


        task.setCompleted(true);
       ToDoListEntity saved= repository.save(task);
       return ToDoMapping.toDto(saved);
    }

    public void deletetask(Long id , Authentication auth){
        ToDoListEntity todo=repository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!todo.getUser().getUsername().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not allowed to update this task");
        }


        repository.delete(todo);
    }

}
