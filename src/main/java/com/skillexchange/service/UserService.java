package com.skillexchange.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillexchange.model.User;
import com.skillexchange.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // register
    public User register(User user) {
        return userRepository.save(user);
    }

    // login
    public User login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
}