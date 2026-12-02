package com.todo.service ;

import com.todo.model.TodoItem ;
import com.todo.repository.TodoRepository ;
import com.todo.exception.ResourceNotFoundException ;

import org.junit.jupiter.api.BeforeEach ;
import org.junit.jupiter.api.Test ;
import org.mockito.Mockito ;
import java.util.Optional ;

import static org.junit.jupiter.api.Assertions.* ;

public class TodoServiceTest{

    private TodoService todoService ;
    private TodoRepository mockRepository ;

    @BeforeEach
    void setUp(){
        mockRepository =Mockito.mock(TodoRepository.class);
        todoService =new TodoService(mockRepository);
    }
    @Test
    void testCreateTodoSuccess(){
        TodoItem newItem =new TodoItem(1L,"Write test cases");
        TodoItem savedItem =new TodoItem(100L,1L,"Write test cases",false);
        
        Mockito.when(mockRepository.save(newItem)).thenReturn(savedItem) ;

        TodoItem createdItem =todoService.createTodo(newItem);

        assertNotNull(createdItem) ;
        assertEquals(100L,createdItem.getId());
        Mockito.verify(mockRepository,Mockito.times(1)).save(newItem);
    }
    @Test
    void testCreateTodoFailsOnEmptyDescription(){
        TodoItem emptyItem =new TodoItem(1L,""); 
        
        assertThrows(IllegalArgumentException.class,() -> {
            todoService.createTodo(emptyItem) ;
        });

        Mockito.verify(mockRepository,Mockito.times(0)).save(emptyItem);
    }
    @Test
    void testUpdateCompletionStatusSuccess(){
        Long taskId =101L;
        TodoItem existingItem =new TodoItem(taskId,1L,"Existing task", false);
        
        Mockito.when(mockRepository.findById(taskId)).thenReturn(Optional.of(existingItem)) ;
        Mockito.when(mockRepository.save(existingItem)).thenReturn(existingItem) ;
        
        TodoItem updatedItem =todoService.updateCompletionStatus(taskId,true) ;
        
        assertTrue(updatedItem.isCompleted()) ;
        Mockito.verify(mockRepository).save(existingItem) ;
    }
    @Test
    void testUpdateCompletionStatusFailsOnNotFound(){
        Long taskId =999L; 
        Mockito.when(mockRepository.findById(taskId)).thenReturn(Optional.empty()) ;
        
        assertThrows(ResourceNotFoundException.class,() ->{
            todoService.updateCompletionStatus(taskId,true);
        });
    }
}