package com.demo.firstdemo;

public class MySQLDatabase implements DataBase{
    @Override
    public void save(String user) {
        System.out.println("MySQLDatabase is saving user");       
    }
}
