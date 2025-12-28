package com.examly.springapp.service;

import com.examly.springapp.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User save(User user);
    List<User> findAll();
    Optional<User> findById(Long id);
    User update(Long id, User user);
}