package com.akash.usermanagement.service;

import com.akash.usermanagement.repository.UserRepository;
import com.akash.usermanagement.model.User;
import com.akash.usermanagement.model.Role;

import java.util.List;
import java.util.UUID;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public void createUser(String name, String email, String password){
        if(name==null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Name can not be empty");
        }
        if(email==null || !email.contains("@")){
            throw new IllegalArgumentException("email is invalid");
        }
        if(password==null || password.length()<8){
            throw new IllegalArgumentException("password must be atleast 8 characters long");
        }

        boolean exists = userRepository.findByEmail(email).isPresent();
        if(exists){
            throw new IllegalArgumentException("user already exists with email: " + email);
        }

        User user  = new User(
                UUID.randomUUID().toString(),
                name,
                email,
                password,
                Role.USER
        );

        userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User findByEmail(String email){
        return userRepository.findByEmail(email).orElseThrow(()->
                new IllegalArgumentException("user not found with email: " + email));
    }

    public void deleteUser(String email){
        User user = findByEmail(email);
        userRepository.deleteByEmail(user.getEmail());
    }

}
