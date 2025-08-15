package com.hehe.view;

import com.hehe.service.TodoListService;
import com.hehe.utils.InputUtil;

public class TodoListView {

    private final TodoListService todoListService;

    public TodoListView(TodoListService todoListService) {
        this.todoListService = todoListService;
    }

    public void showTodoList(){

        while(true){
            todoListService.showTodoLists();
            System.out.println("MENU");
            System.out.println("1. Tambah");
            System.out.println("2. Hapus");
            System.out.println("Q. Keluar)");

            var input = InputUtil.singleInput("Pilih");
            if(input.equals("1")){
                addTodoList();
            }else if(input.equals("2")){
                removeTodoList();
            }else if(input.equals("Q")){
                break;
            }else{
                System.out.println("Pilihan tidak dimengerti.");
            }
        }
    }


    private void addTodoList(){
        System.out.print("Tambah data,\nMasukkan ");
        var todo = InputUtil.singleInput("Todo : ");
        todoListService.addTodoList(todo);
    }
    private void removeTodoList(){
        System.out.print("Hapus data");
        var id = InputUtil.singleInput("masukkan ID : ");
        todoListService.removeTodoList(Integer.parseInt(id));
    }


}
