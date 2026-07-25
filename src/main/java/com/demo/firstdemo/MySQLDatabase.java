package com.demo.firstdemo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class MySQLDatabase implements DataBase {
    @Override
    public void save(String user) {
        System.out.println("MySQLDatabase is saving user: " + user);       
    }
}
