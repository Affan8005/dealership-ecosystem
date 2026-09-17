package com.affan.controller.web;

import com.affan.dto.webapi.SparePartDto;
import com.affan.service.ISpareParClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/service-parts")
public class SparePartClientController {

    @Autowired
    private ISpareParClientService service;

    @GetMapping("/name/{name}")
    public ResponseEntity<SparePartDto> getByName(@PathVariable("name") String name) {

        return new ResponseEntity<>(service.getPartByName(name), HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<List<SparePartDto>> getAll() {

        return new ResponseEntity<>(service.getAllParts(), HttpStatus.OK);

    }

    @GetMapping("/availability/{availability}")
    public ResponseEntity<List<SparePartDto>> getByAvailability
            (@PathVariable("availability") Boolean availability) {

        return new ResponseEntity<>(service.getAvailable(availability), HttpStatus.OK);

    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<SparePartDto>> getByCategory(@PathVariable("category") String category) {

        return new ResponseEntity<>(service.getByCategory(category), HttpStatus.OK);

    }

    @GetMapping("/compatible/with/{compatibleWith}")
    public ResponseEntity<List<SparePartDto>> getByCompatible(@PathVariable("compatibleWith") String compatibleWith) {

        return new ResponseEntity<>(service.getByCompatible(compatibleWith), HttpStatus.OK);

    }

}
