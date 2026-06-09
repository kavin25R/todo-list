package com.example.todoList.controller;

import com.example.todoList.model.Todo;
import com.example.todoList.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todo")
public class TodoController {
    @Autowired
    public TodoService todoService;
    @GetMapping("/get")
    String getTodo(){
        return "Todo";
    }
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable Long id){
        return new ResponseEntity<>(todoService.getById(id), HttpStatusCode.valueOf(200));
    }
    @PostMapping("/create")
    ResponseEntity<Todo> cresteTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createtodo(todo), HttpStatusCode.valueOf(200));
    }
}
