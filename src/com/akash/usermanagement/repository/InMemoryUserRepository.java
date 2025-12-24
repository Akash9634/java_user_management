package com.akash.usermanagement.repository;
import com.akash.usermanagement.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryUserRepository implements UserRepository{

    private final List<User> users = new ArrayList<>();

    @Override
    public void save(User user){
        users.add(user);
    }

    @Override
    public List<User> findAll(){
        return users;
    }

    @Override
    public Optional<User> findByEmail(String email){
        return users.stream().filter(user -> user.getEmail().equals(email)).findFirst();
    }

    @Override
    public void deleteByEmail(String email){
        users.removeIf(user -> user.getEmail().equals(email));
    }
}
