package com.example.todoList.controller;

import com.example.todoList.model.Todo;
import com.example.todoList.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
public class TodoController {
    @Autowired
    public TodoService todoService;
    @GetMapping("/get/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable Long id){
        try {
            Todo createTodo = todoService.getById(id);
            return new ResponseEntity<>(createTodo, HttpStatusCode.valueOf(200));
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/get")
    ResponseEntity<List<Todo>> getTodos(){
        return new ResponseEntity<>(todoService.getTodos(),HttpStatus.OK);
    }
    @PostMapping("/create")
    ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createtodo(todo), HttpStatus.CREATED);
    }
    @PutMapping("/update")
    ResponseEntity<Todo> updateTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    void deleteById(@PathVariable long id){
        todoService.deleteById(id);
    }
}
