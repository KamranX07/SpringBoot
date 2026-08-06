package com.demo.firstdemo.Service;

import org.springframework.stereotype.Service;

import com.demo.firstdemo.Dto.UserDto;
import com.demo.firstdemo.Repository.UserRepository;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<UserDto> getAllUsers() {
        return this.userRepository.findAll();
    }
}
