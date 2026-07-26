package com.demo.firstdemo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "db.type", havingValue = "postgres")
public class PostgresDatabase implements DataBase{
    @Override
    public void save(String user) {
        System.out.println("Postgres is saving user: " + user);
    }
}
