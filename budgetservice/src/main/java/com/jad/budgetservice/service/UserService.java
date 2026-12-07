package com.jad.budgetservice.service;

import com.jad.budgetservice.model.User;
import com.jad.budgetservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(String email, String password) {
        User newUser = new User(email, password);
        return userRepository.save(newUser);
    }


    @Transactional
    public User findByEmail(String email) {
            return userRepository.findByEmail(email);
        }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Altri metodi necessari...
}

