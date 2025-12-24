package com.akash.usermanagement.repository;
import com.akash.usermanagement.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    void save(User user);

    List<User> findAll();

    Optional<User> findByEmail(String email);

    void deleteByEmail(String email);

}
