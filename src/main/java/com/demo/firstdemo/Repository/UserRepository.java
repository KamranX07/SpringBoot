package com.demo.firstdemo.Repository;

import org.springframework.stereotype.Repository;

import com.demo.firstdemo.Dto.UserDto;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    List<UserDto> users = new ArrayList<>();
    
    public UserRepository() {
        users.add(new UserDto(1L, "Kamran", "kamran@test.com"));
        users.add(new UserDto(2L, "Dummy", "dummy@test.com"));
        users.add(new UserDto(3L, "Tester", "tester@test.com"));
    }

    public List<UserDto> findAll() {
        return this.users;
    }
}
