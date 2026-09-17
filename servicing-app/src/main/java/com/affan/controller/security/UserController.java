package com.affan.controller.security;

import com.affan.security.IUserService;
import com.affan.entity.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicing-users")
public class UserController {

    @Autowired
    private IUserService service;

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable("id") Long id) {

        return new ResponseEntity<>(service.findById(id), HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {

        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);

    }

    @PutMapping
    public ResponseEntity<User> update(@RequestBody @Valid User user) {

        return new ResponseEntity<>(service.updateUser(user), HttpStatus.CREATED);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {

        return new ResponseEntity<>(service.deleteUser(id), HttpStatus.OK);

    }

}
