package com.todolist.Repository;

import com.todolist.Entity.ToDoListEntity;
import com.todolist.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ToDoListRepository extends JpaRepository<ToDoListEntity,Long> {
    List<ToDoListEntity> findByUser(UserEntity user);
}
