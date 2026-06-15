package com.example.todoList.service;

import com.example.todoList.model.Todo;
import com.example.todoList.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    public final TodoRepository todoRepository;
    public TodoService(TodoRepository todoRepository){
        this.todoRepository=todoRepository;
    }
    public Todo createtodo(Todo todo){
        return todoRepository.save(todo);
    }
    public Todo getById(Long id){
        return todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo not found"));
    }
    public List<Todo> getTodos(){
        return todoRepository.findAll();
    }
    public Todo updateTodo(Todo todo){
        return todoRepository.save(todo);
    }
    public void deleteTodo(Todo todo){
        todoRepository.delete(todo);
    }
    public void deleteById(Long id){
        todoRepository.deleteById(id);
    }
}
