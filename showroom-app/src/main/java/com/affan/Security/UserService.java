package com.affan.Security;

import com.affan.entity.User;
import com.affan.exception.UserNotFoundException;
import com.affan.repo.IUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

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

    @Override
    public User findById(Long id) {
        return repo.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found with id: "+id));
    }

    @Override
    public User updateUser(User user) {

        User user1 = repo.findById(user.getId())
                .orElseThrow(()-> new UserNotFoundException("User not found with id: "+user.getId()));

        user1.setPassword(bcrypt.encode(user.getPassword()));

        user1.setUsername(user.getUsername());

        user1.setName(user.getName());

        return repo.save(user1);
    }

    @Override
    public String deleteUser(Long id) {

        repo.findById(id).orElseThrow(()-> new UserNotFoundException("user not found with id: "+id));

        repo.deleteById(id);

        return "User deleted with id: "+id;
    }

    @Override
    public List<User> getAll() {

        return repo.findAll();

    }

    public String verify(User user) {

        User user1 = repo.findByUsername(user.getUsername());

        if (user1 == null) {
            throw new UserNotFoundException("user not found with username: "+user.getUsername());
        }

        return "Login Successful";

    }
}
