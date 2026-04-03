package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.User;
import com.klu.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Override
    public User register(User user) {
        return repo.save(user);
    }

    @Override
    public User login(String username, String password) {
        return repo.findByUsernameAndPassword(username, password);
    }

    @Override
    public User getUserByUsername(String username) {
        return repo.findByUsername(username);
    }
}