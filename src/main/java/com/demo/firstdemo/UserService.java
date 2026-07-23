package com.demo.firstdemo;

public class UserService {
    MySQLDatabase mySQLDatabse = new MySQLDatabase();
    public void saveUser (String user) {
        System.out.println("UserService is saving user");
        mySQLDatabse.saveToDB(user);
    }
}
