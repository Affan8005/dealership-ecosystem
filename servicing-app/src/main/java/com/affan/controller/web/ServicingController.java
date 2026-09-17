package com.affan.controller.web;

import com.affan.entity.Servicing;
import com.affan.enums.Status;
import com.affan.service.IServicingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/service")
public class ServicingController {

    @Autowired
    private IServicingService service;

    @PostMapping
    public ResponseEntity<Servicing> addService(@RequestBody @Valid Servicing servicing) {

        return new ResponseEntity<>(service.addService(servicing), HttpStatus.CREATED);

    }

    @PutMapping
    public ResponseEntity<Servicing> updateService(@RequestBody @Valid Servicing servicing) {

        return new ResponseEntity<>(service.updateService(servicing), HttpStatus.OK);

    }

    @PatchMapping("/{id}/car-no/{carno}/cust-name/{customer-name}")
    public ResponseEntity<Servicing> updateCarNoCustomerName(@PathVariable("id") Long id,
                                                             @PathVariable("carno") @NotBlank String carNo,
                                                             @PathVariable("customer-name") @NotBlank String customerName) {

        return new ResponseEntity<>(service.updateCarNoAndCustomerName(id, carNo, customerName), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Servicing> getById(@PathVariable("id") Long id) {

        return new ResponseEntity<>(service.findById(id), HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<List<Servicing>> getAll() {

        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);

    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteService(@PathVariable("id") Long id) {

        return new ResponseEntity<>(service.deleteService(id), HttpStatus.OK);

    }

    @GetMapping("/car-no/{car-no}")
    public ResponseEntity<Servicing> getByCarNo(@PathVariable("car-no") String carNo) {

        return new ResponseEntity<>(service.findByCarNo(carNo), HttpStatus.OK);

    }

    @GetMapping("/customer/name/{customer-name}")
    public ResponseEntity<Servicing> getByCustomerName(@PathVariable("customer-name") String customerName) {

        return new ResponseEntity<>(service.findByCustomerName(customerName), HttpStatus.OK);

    }

    @GetMapping("/customer/phone/{customer-phone}")
    public ResponseEntity<Servicing> getByCustomerContact(@PathVariable("customer-phone") String customerPhone) {

        return new ResponseEntity<>(service.findByCustomerPhone(customerPhone), HttpStatus.OK);

    }

    @GetMapping("/car/name/{car-name}")
    public ResponseEntity<List<Servicing>> getByCarName(@PathVariable("car-name") String carName) {

        return new ResponseEntity<>(service.findByCarName(carName), HttpStatus.OK);

    }

    @GetMapping("/issue/contains/{issue}")
    public ResponseEntity<List<Servicing>> getByIssueSummary(@PathVariable("issue") String issue) {

        return new ResponseEntity<>(service.findByIssueSummaryContaining(issue), HttpStatus.OK);

    }

    @GetMapping("/date/entry/{doe}")
    public ResponseEntity<List<Servicing>> getByDateEntry(@PathVariable("doe") LocalDate DOE) {

        return new ResponseEntity<>(service.findByDateOfEntry(DOE), HttpStatus.OK);

    }

    @GetMapping("/date/delivery/{dod}")
    public ResponseEntity<List<Servicing>> getByDateDelivery(@PathVariable("dod") LocalDate DOD) {

        return new ResponseEntity<>(service.findByDateOfDelivery(DOD), HttpStatus.OK);

    }

    @GetMapping("/part/replaced/{part}")
    public ResponseEntity<List<Servicing>> getByPartsReplaced(@PathVariable("part") String part) {

        return new ResponseEntity<>(service.findByPartsReplacedContaining(part), HttpStatus.OK);

    }

    @GetMapping("/mechanic/name/{mechanic}")
    public ResponseEntity<List<Servicing>> getByMechanicName(@PathVariable("mechanic") String mechanicName) {

        return new ResponseEntity<>(service.findByMechanicName(mechanicName), HttpStatus.OK);

    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Servicing>> getByStatus(@PathVariable("status") Status status) {

        return new ResponseEntity<>(service.findByStatus(status), HttpStatus.OK);

    }



}
