package com.affan.Security;

import com.affan.entity.User;

import java.util.List;

public interface IUserService {

    User register(User user);

    User findById(Long id);

    User updateUser(User user);

    String deleteUser(Long id);

    List<User> getAll();

    String verify(User user);

}
