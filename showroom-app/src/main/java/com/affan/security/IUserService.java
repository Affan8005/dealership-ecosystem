package com.affan.security;

import com.affan.dto.auth.LoginRequest;
import com.affan.entity.User;

import java.util.List;

public interface IUserService {

    User register(User user);

    User findById(Long id);

    User updateUser(User user);

    String deleteUser(Long id);

    List<User> getAll();

    String verify(LoginRequest request);

}
