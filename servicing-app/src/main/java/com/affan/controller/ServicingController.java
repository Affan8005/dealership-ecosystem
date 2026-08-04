package com.affan.controller;

import com.affan.entity.Servicing;
import com.affan.service.IServicingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service")
public class ServicingController {

    @Autowired
    private IServicingService service;

    @PostMapping
    public ResponseEntity<Servicing> addService(@RequestBody Servicing servicing) {
        return new ResponseEntity<>(service.addService(servicing), HttpStatus.CREATED);
    }

}
