package com.hehe.utils;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner  scanner = new Scanner(System.in);

    public static String singleInput(String info){
        System.out.print(info + " : ");
        return scanner.next();
    }

}
