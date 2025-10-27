package com.todolist.Controller;


import com.todolist.Dto.ToDoDto;
import com.todolist.Service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.todolist.Entity.ToDoListEntity;
import com.todolist.Service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class ToDoListController {

    @Autowired
    private ToDoService toDoListService;

    @PostMapping("/add")
    public ResponseEntity<?> addTask(@RequestParam String task, Authentication auth) {
        return ResponseEntity.ok(toDoListService.addtask(task, auth));
    }

    @GetMapping("/list")
    public ResponseEntity<List<ToDoDto>> getTasks(Authentication auth) {
        return ResponseEntity.ok(toDoListService.getUserTasks(auth));
    }

    @PutMapping("/complete/{id}")
    public ResponseEntity<?> markCompleted(@PathVariable Long id, Authentication auth) {
        return ResponseEntity.ok(toDoListService.markComplete(id, auth));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id, Authentication auth) {
        toDoListService.deletetask(id, auth);
        return ResponseEntity.ok("Task deleted");
    }
}
