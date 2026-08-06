package com.affan.controller;

import com.affan.entity.Servicing;
import com.affan.service.IServicingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/service")
public class ServicingController {

    @Autowired
    private IServicingService service;

    @PostMapping
    public ResponseEntity<Servicing> addService(@RequestBody Servicing servicing) {

        return new ResponseEntity<>(service.addService(servicing), HttpStatus.CREATED);

    }

    @PutMapping
    public ResponseEntity<Servicing> updateService(@RequestBody Servicing servicing) {

        return new ResponseEntity<>(service.updateService(servicing), HttpStatus.OK);

    }

    @PatchMapping("/{id}/car-no/{carno}")
    public ResponseEntity<Servicing> updateCarNo(@PathVariable("id") Long id, @PathVariable("carno") String carNo) {

        return new ResponseEntity<>(service.updateCarNo(id, carNo), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Servicing> getById(@PathVariable("id") Long id) {

        return new ResponseEntity<>(service.findById(id), HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<List<Servicing>> getAll() {

        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);

    }

}
