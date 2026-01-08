package com.github.diszexuf.springdbdemo.repository;

import com.github.diszexuf.springdbdemo.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Long id);

    List<User> findAll();

    User save(User user);

    void deleteById(Long id);
}
