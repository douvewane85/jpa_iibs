package com.iibs.repository;

import java.util.List;

import com.iibs.entity.User;

public interface UserRepository {
    User save(User entity);
    User findById(Long id);
    void update(User entity);
    void delete(User entity);
    List<User> findAll();
 
}
