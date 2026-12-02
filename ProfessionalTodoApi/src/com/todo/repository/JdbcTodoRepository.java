package com.todo.repository ;

import com.todo.model.TodoItem ;
import java.sql.* ;
import java.util.ArrayList ;
import java.util.List ;
import java.util.Optional ;

public class JdbcTodoRepository implements TodoRepository{

    private static final String JDBC_URL="jdbc:mysql://localhost:3306/todo_db";
    private static final String USER="root";
    private static final String PASSWORD="h7g2b.q/A"; 

    private Connection getConnection() throws SQLException{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver") ; 
        } catch (ClassNotFoundException e){
            throw new SQLException("Driver not found",e);
        }
        return DriverManager.getConnection(JDBC_URL,USER,PASSWORD);
    }

    private TodoItem mapRow(ResultSet rs)throws SQLException{
        return new TodoItem(
            rs.getLong("id") ,
            rs.getLong("user_id") ,
            rs.getString("description") ,
            rs.getBoolean ("is_completed")
        );
    }

    @Override
    public TodoItem save(TodoItem item){
        String sql = (item.getId()==null) 
            ? "INSERT INTO todo_items (user_id,description,is_completed)VALUES(?, ?, ?)"
            : "UPDATE todo_items SET description=?, is_completed= ? WHERE id= ?";

        try (Connection conn =getConnection();
             PreparedStatement ps= conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){

            if (item.getId()== null){
                ps.setLong(1,item.getUserId());
                ps.setString(2,item.getDescription());
                ps.setBoolean(3,item.isCompleted());
            } else{
                ps.setString(1,item.getDescription());
                ps.setBoolean(2,item.isCompleted());
                ps.setLong(3,item.getId());
            }

            ps.executeUpdate() ;

            if (item.getId()== null) {
                try (ResultSet generatedKeys= ps.getGeneratedKeys()){
                    if (generatedKeys.next()){
                        item.setId(generatedKeys.getLong(1)) ;
                    }
                }
            }
            return item ;
        } catch (SQLException e){
            e.printStackTrace() ;
            return null ;
        }
    }

    @Override
    public List<TodoItem>findAllByUserId(Long userId){
        List<TodoItem>todos= new ArrayList<>();
        String sql="SELECT * FROM todo_items WHERE user_id= ?";
        try (Connection conn= getConnection();
             PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setLong(1,userId) ;
            try (ResultSet rs= ps.executeQuery()){
                while (rs.next()){
                    todos.add(mapRow(rs)) ;
                }
            }
        } catch (SQLException e){
            e.printStackTrace() ;
        }
        return todos ;
    }

    @Override
    public Optional<TodoItem>findById(Long id){
        String sql="SELECT * FROM todo_items WHERE id= ?";
        try (Connection conn=getConnection();
             PreparedStatement ps =conn.prepareStatement(sql)){
            ps.setLong(1, id) ;
            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return Optional.of(mapRow(rs)) ;
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return Optional.empty() ;
    }

    @Override
    public boolean deleteById(Long id){
        String sql= "DELETE FROM todo_items WHERE id= ?";
        try (Connection conn= getConnection();
             PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setLong(1,id);
            return ps.executeUpdate()>0;
        } catch (SQLException e){
            e.printStackTrace() ;
            return false ;
        }
    }
}