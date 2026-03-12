package com.pwk.springboot26.service.impl;

import com.pwk.springboot26.pojo.User;
import com.pwk.springboot26.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public List<User> findAll() {
        System.out.println();
        return List.of();
    }
}
