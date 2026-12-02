module ProfessionalTodoApi{
    requires java.sql ;
    
    opens com.todo.service to org.junit.platform.commons ;
    
    requires org.junit.jupiter.api ;
    requires org.mockito ;
}