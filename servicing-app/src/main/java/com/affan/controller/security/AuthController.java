package com.affan.controller.security;

//import com.affan.dto.auth.LoginRequest;
import com.affan.dto.auth.LoginRequest;
import com.affan.security.IUserService;
import com.affan.entity.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service-auth")
public class AuthController {

    @Autowired
    private IUserService service;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody @Valid User user) {

        return new ResponseEntity<>(service.register(user), HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Valid LoginRequest request) {

        return new ResponseEntity<>(service.verify(request), HttpStatus.OK);

    }

}
