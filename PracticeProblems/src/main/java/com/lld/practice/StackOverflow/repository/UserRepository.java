package com.lld.practice.StackOverflow.repository;
import com.lld.practice.StackOverflow.model.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {
    Map<String, User> users = new ConcurrentHashMap<>();

    public void addUser(User user){
        users.put(user.getId(), user);
    }

    public User getUserById(String id){
        return users.get(id);
    }
}
