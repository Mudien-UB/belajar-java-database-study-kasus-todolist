package com.hehe.repository;

import com.hehe.model.TodoList;
import com.hehe.utils.ConnectionUtil;
import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TodoListRepositoryTest {

    private HikariDataSource dataSource;
    private TodoListRepository todoListRepository;

    @BeforeEach
    public void setup(){
        dataSource = ConnectionUtil.getDataSource();
        todoListRepository = new TodoListRepositoryImpl(dataSource);
    }

    @AfterEach
    public void tearDown(){
        dataSource.close();
    }

    @Test
    public void testInsert(){
        TodoList todoList = new TodoList("Menyapu");
        todoListRepository.add(todoList);
    }

    @Test
    public void testRemove(){
        System.out.println(todoListRepository.removeByid(1));
    }

    @Test
    public void testGetAll(){
        todoListRepository.add(new TodoList("Menyapu"));
        todoListRepository.add(new TodoList("Menyulak"));
        todoListRepository.add(new TodoList("Mengepel"));

        todoListRepository.findAll().forEach(System.out::println);

    }



}
