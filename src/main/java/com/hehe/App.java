package com.hehe;

import com.hehe.repository.TodoListRepository;
import com.hehe.repository.TodoListRepositoryImpl;
import com.hehe.service.TodoListService;
import com.hehe.service.TodoListServiceImpl;
import com.hehe.utils.ConnectionUtil;
import com.hehe.view.TodoListView;

import javax.sql.DataSource;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        DataSource dataSource = ConnectionUtil.getDataSource();
        TodoListRepository todoListRepository = new TodoListRepositoryImpl(dataSource);
        TodoListService todoListService = new TodoListServiceImpl(todoListRepository);
        TodoListView todoListView = new TodoListView(todoListService);

        todoListView.showTodoList();

    }
}
