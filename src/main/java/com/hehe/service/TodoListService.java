package com.hehe.service;

import com.hehe.model.TodoList;

public interface TodoListService {

    void showTodoLists();

    void addTodoList(String todo);

    void removeTodoList(Integer id);


}
