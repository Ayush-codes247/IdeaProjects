package com.ayush.todo.repository;

import com.ayush.todo.Model.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ToDoRepository extends JpaRepository<ToDo, Long> {

}
