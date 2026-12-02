package com.todo.model ;

public class TodoItem{
    private Long id ;
    private Long userId; 
    private String description ;
    private boolean isCompleted ;

    public TodoItem(Long userId,String description){
        this.userId =userId;
        this.description =description;
        this.isCompleted =false;
    }

    public TodoItem(Long id,Long userId,String description,boolean isCompleted){
        this.id =id;
        this.userId =userId;
        this.description =description;
        this.isCompleted =isCompleted;
    }
    public Long getId(){
        return id ;
    }
    public void setId(Long id){
        this.id =id;
    }
    public Long getUserId(){
        return userId ;
    }
    public void setUserId(Long userId){
        this.userId =userId;
    }

    public String getDescription(){
        return description ;
    }
    public void setDescription(String description){
        this.description =description;
    }
    public boolean isCompleted(){
        return isCompleted ;
    }
    public void setCompleted(boolean completed){
        isCompleted =completed;
    }
}