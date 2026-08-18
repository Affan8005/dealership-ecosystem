package com.affan.repo;

import com.affan.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserRepo extends JpaRepository<User, String> {

    public User findByUsername(String username);

}
