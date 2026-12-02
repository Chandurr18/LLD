package com.lld.practice.StackOverflow.service;

import com.lld.practice.StackOverflow.model.User;
import com.lld.practice.StackOverflow.repository.UserRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User createUser(String id, String name, String email){
        User user = new User(id, name, email);

        userRepository.addUser(user);

        return user;
    }
}
