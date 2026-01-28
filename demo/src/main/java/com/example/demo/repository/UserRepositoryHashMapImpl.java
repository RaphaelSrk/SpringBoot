package com.example.demo.repository;

import com.example.demo.domain.User;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepositoryHashMapImpl implements UserRepository{

    private final Map<Integer, User> users = new HashMap<>();
    private int counter = 1;

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public User save(User user) {
        if(user.getId() == null){
        user.setId(counter++);}
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public User findById(int id){
        return users.get(id);
    }
    @Override
    public void deleteById(int id){
        users.remove(id);
    }
}
