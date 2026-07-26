package com.demo.firstdemo;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    DataBase dataBase;
    Configurations configurations;
    // Constructor
    public UserService(DataBase dataBase, Configurations configurations) {
        this.dataBase = dataBase;
        this.configurations = configurations;
    }
    public void saveUser (String user) {
        System.out.println("UserService is saving user: " + user + " with property: " + configurations.getType());
        dataBase.save(user);
    }
}
