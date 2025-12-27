package com.example.spring_boot_todo_application.repository;

import com.example.spring_boot_todo_application.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Integer> {

}
