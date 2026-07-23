package com.demo.firstdemo;

public class PostgresDatabase implements DataBase{
    @Override
    public void save(String user) {
        System.out.println("Postgres is saving user");
    }
}
