
package com.todo.controller ;

import com.todo.model.TodoItem ;
import com.todo.service.TodoService ;
import java.util.List ;

public class TodoController{

    private final TodoService todoService ;

    
    public TodoController(TodoService todoService){
        this.todoService =todoService;
    }

    
    public TodoItem createTodo(Long userId,TodoItem item){
        System.out.println("CONTROLLER:Received POST request to create task.");
        item.setUserId(userId) ;
        return todoService.createTodo(item) ;
    }

    public List<TodoItem> getAllTodos(Long userId){
        System.out.println("CONTROLLER:Received GET request for user "+ userId);
        return todoService.getTodosByUser(userId);
    }

    public TodoItem updateStatus(Long id,boolean isCompleted){
        System.out.println("CONTROLLER: Received PUT request to update status of "+id);
        return todoService.updateCompletionStatus(id,isCompleted);
    }

    public boolean deleteTodo(Long id){
        System.out.println("CONTROLLER:Received DELETE request for task "+id);
        return true ; 
    }
}