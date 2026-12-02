package com.todo.controller ;

import com.todo.repository.JdbcTodoRepository ;
import com.todo.repository.TodoRepository ;
import com.todo.service.TodoService ;
import com.todo.model.TodoItem ;
import java.util.List ;

public class MainApplication{

    public static void main(String[] args){
        System.out.println("---Starting Professional To-Do API Server Simulation---");
        
        TodoRepository repository =new JdbcTodoRepository();
        System.out.println("Repository layer (JDBC) initialized.") ;

        TodoService service =new TodoService(repository);
        System.out.println("Service layer(SRP) initialized and connected to Repository(Abstraction).");

        TodoController controller =new TodoController(service);
        System.out.println("Controller layer (RESTful simulation) initialized.") ;

        System.out.println("\n---Server is READY and listening on conceptual endpoints(e.g., :8080/api) ---\n");
        
        Long testUserId = 1L; 

        System.out.println("SIMULATING: POST /api/users/1/todos") ;
        TodoItem newTask =new TodoItem(testUserId,"Implement JUnit Test Cases");
        TodoItem savedTask =controller.createTodo(testUserId,newTask);
        System.out.println("RESULT:Task saved successfully with ID: "+savedTask.getId());

        System.out.println("\nSIMULATING:GET /api/users/1/todos");
        List<TodoItem>todos =controller.getAllTodos(testUserId);
        System.out.println("RESULT:Fetched "+todos.size()+" tasks from MySQL.");
        todos.forEach(t ->System.out.println("- ID "+t.getId()+": "+t.getDescription() + (t.isCompleted() ?" [DONE]" : "")));
    }
}