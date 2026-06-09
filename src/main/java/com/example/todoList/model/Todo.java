package com.example.todoList.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Todo {
    @Id
    @GeneratedValue
    Long id;
    String titles;
    String description;
    boolean isCompleted;
    public Todo(){}
    public void get(String titles,String description,boolean isCompleted){
        this.titles=titles;
        this.description=description;
        this.isCompleted=isCompleted;
    }
    public String getTitles(){
        return titles;
    }
    public String getDescription(){
        return description;
    }
    public boolean getIsCompleted(){
        return isCompleted;
    }
}
