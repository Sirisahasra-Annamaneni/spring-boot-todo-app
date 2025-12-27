package com.example.spring_boot_todo_application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.spring_boot_todo_application.model.Todo;
import com.example.spring_boot_todo_application.repository.TodoRepository;

@Service
public class TodoService {
    private final TodoRepository repo;
    
    public TodoService(TodoRepository repo){
        this.repo = repo;
    }

    public List<Todo> getAllTodos(){
        return repo.findAll();
    }

    public void saveTodo(Todo t){
        repo.save(t);
    }

    public void deleteTodo(Integer id) {
        repo.deleteById(id);
    }

    public Todo getTodoById(Integer id) {
        return repo.findById(id).orElse(null);
    }
}
