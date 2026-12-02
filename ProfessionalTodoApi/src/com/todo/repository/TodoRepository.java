package com.todo.repository;

import com.todo.model.TodoItem ;
import java.util.List ;
import java.util.Optional ;

public interface TodoRepository{
    TodoItem save(TodoItem item) ;
    List<TodoItem>findAllByUserId(Long userId) ;
    Optional<TodoItem>findById(Long id) ;
    boolean deleteById(Long id) ;
}