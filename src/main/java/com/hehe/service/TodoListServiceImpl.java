package com.hehe.service;

import com.hehe.model.TodoList;
import com.hehe.repository.TodoListRepository;
import com.hehe.repository.TodoListRepositoryImpl;

import java.util.List;

public class TodoListServiceImpl implements TodoListService {

    private TodoListRepository todoListRepository;

    public TodoListServiceImpl(TodoListRepository todoListRepository) {
        this.todoListRepository = todoListRepository;
    }

    @Override
    public void showTodoLists() {
        List<TodoList>  todoLists = todoListRepository.findAll();

        System.out.println("== Todo Lists ==");
        System.out.println("id |\t\t todo");
        todoLists.forEach(System.out::println);

    }

    @Override
    public void addTodoList(String todo) {
        TodoList todoList = new TodoList(todo);
        todoListRepository.add(todoList);
        System.out.println("Data berhasil ditambahkan.");
    }

    @Override
    public void removeTodoList(Integer id) {
        if(todoListRepository.removeByid(id)){
            System.out.println("Data berhasil dihapus.");
        }else{
            System.out.println("Data gagal dihapus");
        }
    }
}
