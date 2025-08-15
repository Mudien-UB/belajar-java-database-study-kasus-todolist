package com.hehe.repository;

import com.hehe.model.TodoList;

import java.util.List;

public interface TodoListRepository {


    void add(TodoList todoList);

    boolean removeByid(Integer id);

    List<TodoList> findAll();
}
