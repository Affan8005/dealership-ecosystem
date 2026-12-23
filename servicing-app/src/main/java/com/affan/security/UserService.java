package com.affan.security;

import com.affan.dto.auth.LoginRequest;
import com.affan.entity.User;
import com.affan.exception.UserNotFoundException;
import com.affan.repo.IUserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService{

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private IUserRepo repo;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authManager;

    BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);

    @Override
    public User register(User user) {

        user.setPassword(bcrypt.encode(user.getPassword()));

        User newUser = repo.save(user);

        log.info("New User registered with id: {}", newUser.getId());

        return newUser;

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

        User updatedUser = repo.save(user1);

        log.info("User updated with id: {}", updatedUser.getId());

        return updatedUser;
    }

    @Override
    public String deleteUser(Long id) {

        repo.findById(id).orElseThrow(()-> new UserNotFoundException("user not found with id: "+id));

        repo.deleteById(id);

        log.info("User deleted with id: {}", id);

        return "User deleted with id: "+id;
    }

    @Override
    public List<User> getAll() {

        return repo.findAll();

    }

    @Override
    public String verify(LoginRequest request) {

        log.debug("Login request received");

        Authentication authentication =
                authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        log.trace("User credentials authenticated");

        List<String> allowedRoles = List.of( // Only these roles are allowed to log in from this app
                "ROLE_SUPER_ADMIN",
                "ROLE_SERVICING_ADMIN",
                "ROLE_SERVICING_USER"
        );

        boolean allowed = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(allowedRoles::contains);

        if (!allowed) {
            throw new AccessDeniedException("This account can't log in to the Servicing app");
        }

        log.trace("User role validated");

        String token = jwtService.generateToken(
                authentication.getName(),
                authentication.getAuthorities());

        log.info("User login successful");

        return token;

    }
}
