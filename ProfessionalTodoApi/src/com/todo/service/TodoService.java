package com.todo.service ;

import com.todo.model.TodoItem ;
import com.todo.repository.TodoRepository ;
import com.todo.exception.ResourceNotFoundException ;
import java.util.List ;
import java.util.Optional ;

public class TodoService{

    private final TodoRepository todoRepository ;

    public TodoService(TodoRepository todoRepository){
        this.todoRepository= todoRepository;
    }
    public TodoItem createTodo(TodoItem item){
        if (item.getDescription() ==null || item.getDescription().trim().isEmpty()){
            throw new IllegalArgumentException("Task description cannot be empty.");
        }
        
        return todoRepository.save(item) ;
    }
    public TodoItem updateCompletionStatus(Long id,boolean isCompleted){
        Optional<TodoItem>itemOpt= todoRepository.findById(id);
        if (itemOpt.isEmpty()){
             throw new ResourceNotFoundException("TodoItem with ID " +id +" not found.");
        }
        TodoItem item =itemOpt.get();
        item.setCompleted(isCompleted) ;
        return todoRepository.save(item); 
    }
    public List<TodoItem>getTodosByUser(Long userId){
        return todoRepository.findAllByUserId(userId) ;
    }
}