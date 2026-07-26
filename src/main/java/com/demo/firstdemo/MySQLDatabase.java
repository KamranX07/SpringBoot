package com.demo.firstdemo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "db.type", havingValue = "mysql")
public class MySQLDatabase implements DataBase {
    @Override
    public void save(String user) {
        System.out.println("MySQLDatabase is saving user: " + user);       
    }
}
