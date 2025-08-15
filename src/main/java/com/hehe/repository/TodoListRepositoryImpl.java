package com.hehe.repository;

import com.hehe.model.TodoList;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TodoListRepositoryImpl implements TodoListRepository {

    private DataSource dataSource;

    public TodoListRepositoryImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void add(TodoList todoList) {
        String Sql = "INSERT INTO todolist(todo) VALUES (?)";

        try(Connection conn = dataSource.getConnection()){
            PreparedStatement pstmt = conn.prepareStatement(Sql);

            pstmt.setString(1, todoList.getTodo());
            pstmt.executeUpdate();

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean removeByid(Integer id) {

        if(!isExistThisId(id)){
            return false;
        }

        String Sql = "DELETE FROM todolist WHERE id = ?";
        try(Connection conn = dataSource.getConnection()){
            PreparedStatement pstmt = conn.prepareStatement(Sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();

            return true;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    private boolean isExistThisId(Integer id) {
        String Sql = "SELECT * FROM todolist WHERE id = ?";
        try(Connection conn = dataSource.getConnection()){

            PreparedStatement pstmt = conn.prepareStatement(Sql);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                return true;
            }else {
                return false;
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<TodoList> findAll() {
        String sql = "SELECT * FROM todolist";

        try(Connection conn = dataSource.getConnection()){
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            List<TodoList> list = new ArrayList<>();
            while(rs.next()){
                TodoList todoList = new TodoList(
                        rs.getInt("id"),
                        rs.getString("todo")
                );
                list.add(todoList);
            }

            return list;

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
