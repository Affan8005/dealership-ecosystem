package com.affan.controller;

import com.affan.Security.IUserService;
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
@RequestMapping("register")
public class SecurityController {

    @Autowired
    private IUserService service;

    @PostMapping
    public ResponseEntity<User> register(@RequestBody @Valid User user) {

        return new ResponseEntity<>(service.register(user), HttpStatus.CREATED);

    }

}
