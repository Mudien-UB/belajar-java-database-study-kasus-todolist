package com.hehe.utils;

import com.zaxxer.hikari.HikariDataSource;

public class ConnectionUtil {

    private static final HikariDataSource dataSource;

    static {
        dataSource = new HikariDataSource();

        // setup connection
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/belajar_java_todolist");
        dataSource.setUsername("root");
        dataSource.setPassword("root");

        // pool
        dataSource.setMaximumPoolSize(10);
        dataSource.setMinimumIdle(5);
        dataSource.setIdleTimeout(60_000);
        dataSource.setMaxLifetime(60 * 60 * 1000);
    }


    public static HikariDataSource getDataSource() {
        return dataSource;
    }
}
