package com.affan.controller.web;

import com.affan.entity.SparePart;
import com.affan.service.ISparePartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parts")
public class SparePartController {

    @Autowired
    private ISparePartService service;

    @PostMapping
    public ResponseEntity<SparePart> add(@RequestBody
                                         @Valid SparePart part) {
        return new ResponseEntity<>(service.addPart(part), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<SparePart> update(@RequestBody
                                            @Valid SparePart part) {
        return new ResponseEntity<>(service.updatePart(part), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePart(@PathVariable("id") Long id) {
        return new ResponseEntity<>(service.deletePartById(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<SparePart>> getAll() {
        return new ResponseEntity<>(service.searchAllParts(), HttpStatus.OK);
    }

    @GetMapping("/availability/{availability}")
    public ResponseEntity<List<SparePart>> getByAvailability(@PathVariable("availability") Boolean availability) {
        return new ResponseEntity<>(service.findByAvailability(availability), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SparePart> getSparePartById(@PathVariable("id") Long id) {
        return new ResponseEntity<>(service.getPart(id), HttpStatus.OK);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<SparePart> getByName(@PathVariable("name") String name) {
        return new ResponseEntity<>(service.findByPartName(name), HttpStatus.OK);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<SparePart>> getByCategory(@PathVariable("category") String category) {
        return new ResponseEntity<>(service.findByCategory(category), HttpStatus.OK);
    }

    @GetMapping("/location/{warehouseLocation}")
    public ResponseEntity<List<SparePart>> getByWarehouseLocation(@PathVariable("warehouseLocation") String warehouseLocation) {
        return new ResponseEntity<>(service.findByWarehouseLocation(warehouseLocation), HttpStatus.OK);
    }

    @GetMapping("/manufacturer/{manufacturer}")
    public ResponseEntity<List<SparePart>> getByManufacturer(@PathVariable("manufacturer") String manufacturer) {
        return new ResponseEntity<>(service.findByManufacturer(manufacturer), HttpStatus.OK);
    }

    @GetMapping("/compatibile-with/{compatibleWith}")
    public ResponseEntity<List<SparePart>> getByCompatibleWith (@PathVariable("compatibleWith") String compatibleWith) {
        return new ResponseEntity<>(service.findByCompatibleWith(compatibleWith), HttpStatus.OK);
    }

}
