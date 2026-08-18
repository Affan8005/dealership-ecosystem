package com.affan.Security;

import com.affan.entity.User;
import com.affan.repo.IUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IUserService{

    @Autowired
    private IUserRepo repo;

    BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);

    @Override
    public User register(User user) {

        user.setPassword(bcrypt.encode(user.getPassword()));

        return repo.save(user);

    }
}
