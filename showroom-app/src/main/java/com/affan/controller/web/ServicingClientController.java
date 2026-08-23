package com.affan.controller.web;

import com.affan.dto.webapi.ServicingDto;
import com.affan.enums.Status;
import com.affan.service.IServicingClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/car-service")
public class ServicingClientController {

    @Autowired
    private IServicingClientService service;

    @GetMapping
    public ResponseEntity<List<ServicingDto>> getAll() {

        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);

    }

    @GetMapping("/car-no/{carno}")
    public ResponseEntity<ServicingDto> getByCarNo(@PathVariable("carno") String carNo) {

        return new ResponseEntity<>(service.findByCarNo(carNo), HttpStatus.OK);

    }

    @GetMapping("/car-name/{carname}")
    public ResponseEntity<List<ServicingDto>> getByCarName(@PathVariable("carname") String carName) {

        return new ResponseEntity<>(service.findByCarName(carName), HttpStatus.OK);

    }

    @GetMapping("/cust-name/{custname}")
    public ResponseEntity<ServicingDto> getByCustomerName(@PathVariable("custname") String customerName) {

        return new ResponseEntity<>(service.findByCustomerName(customerName), HttpStatus.OK);

    }

    @GetMapping("/cust-phone/{custphone}")
    public ResponseEntity<ServicingDto> getByCustomerPhone(@PathVariable("custphone") String customerPhone) {

        return new ResponseEntity<>(service.findByCustomerPhone(customerPhone), HttpStatus.OK);

    }

    @GetMapping("/date-entry/{doe}")
    public ResponseEntity<List<ServicingDto>> getByDateEntry(@PathVariable("doe")LocalDate DOE) {

        return new ResponseEntity<>(service.findByDateOfEntry(DOE), HttpStatus.OK);

    }

    @GetMapping("/date-delivery/{dod}")
    public ResponseEntity<List<ServicingDto>> getByDateDelivery(@PathVariable("dod")LocalDate DOD) {

        return new ResponseEntity<>(service.findByDateOfDelivery(DOD), HttpStatus.OK);

    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ServicingDto>> getByStatus(@PathVariable("status") Status status) {

        return new ResponseEntity<>(service.findByStatus(status), HttpStatus.OK);

    }

}
