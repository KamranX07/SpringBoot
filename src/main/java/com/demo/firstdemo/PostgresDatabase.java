package com.demo.firstdemo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class PostgresDatabase implements DataBase{
    @Override
    public void save(String user) {
        System.out.println("Postgres is saving user: " + user);
    }
}
