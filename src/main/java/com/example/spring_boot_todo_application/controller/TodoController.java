package com.example.spring_boot_todo_application.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.spring_boot_todo_application.model.Todo;
import com.example.spring_boot_todo_application.service.TodoService;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class TodoController {
    private final TodoService service;
    
    public TodoController(TodoService service) {
        this.service = service;
    }    

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("todos", service.getAllTodos());
        model.addAttribute("todo",new Todo());
        return "index";
    }

    @GetMapping("/index")
    public String indexRedirect() {
        return "redirect:/";
    }

    @PostMapping("/add")
    public String addTodo(@ModelAttribute Todo todo) {
        service.saveTodo(todo);
        return "redirect:/";
    }
     @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.deleteTodo(id);
        return "redirect:/";
    }

    @GetMapping("/complete/{id}")
    public String complete(@PathVariable Integer id) {
        Todo todo = service.getTodoById(id);
        todo.setCompleted(true);
        service.saveTodo(todo);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editTodo(@PathVariable Integer id, Model model) {
        Todo todo = service.getTodoById(id);
        model.addAttribute("todo", todo);
        return "edit";
    }

    @PostMapping("/update")
    public String updateTodo(@ModelAttribute Todo todo) {
        service.saveTodo(todo);
        return "redirect:/";
    }

    
    
}
