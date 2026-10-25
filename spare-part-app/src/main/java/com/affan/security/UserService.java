package com.affan.security;

import com.affan.dto.LoginRequest;
import com.affan.entity.User;
import com.affan.exception.UserNotFoundException;
import com.affan.repo.IUserRepo;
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
public class UserService implements IUserService {

    @Autowired
    private IUserRepo repo;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authManager;

    BCryptPasswordEncoder bCrypt = new BCryptPasswordEncoder(12);

    @Override
    public User register(User user) {

        user.setPassword(bCrypt.encode(user.getPassword()));

        return repo.save(user);

    }

    @Override
    public User findById(Long id) {

        return repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: "+id));

    }

    @Override
    public User updateUser(User user) {
        User user1 = repo.findById(user.getId())
                .orElseThrow(()-> new UserNotFoundException("User not found with id: "+user.getId()));

        user1.setPassword(bCrypt.encode(user.getPassword()));

        user1.setUsername(user.getUsername());

        user1.setName(user.getName());

        return repo.save(user1);
    }

    @Override
    public String deleteUser(Long id) {

        repo.findById(id).orElseThrow(() -> new UserNotFoundException("user not found with id: "+id));

        repo.deleteById(id);

        return "User deleted with id: "+id;
    }

    @Override
    public List<User> getAll() {
        return repo.findAll();
    }

    @Override
    public String verify(LoginRequest request) {

        Authentication authentication =
                authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        List<String> allowedRoles = List.of(
                "ROLE_SUPER_ADMIN",
                "ROLE_SPARE_PART_ADMIN",
                "ROLE_SPARE_PART_USER"
        );

        boolean allowed = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(allowedRoles::contains);

        if (!allowed) {
            throw new AccessDeniedException("This account can't log in to the Spare Part app");
        }

        return jwtService.generateToken(
                authentication.getName(),
                authentication.getAuthorities());

    }
}
