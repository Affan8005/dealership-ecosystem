package com.affan.controller;

import com.affan.dto.SparePart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@RestController
@RequestMapping("/partclient")
public class SparePartClientController {

    @Autowired
    private WebClient webClient;

    @GetMapping("/byname/{name}")
    public ResponseEntity<SparePart> getByName(@PathVariable("name") String name) {
        return new ResponseEntity<>(webClient.get()
                .uri("/getbyname/{name}",name)
                .retrieve()
                .bodyToMono(SparePart.class)
                .block(), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<SparePart>> getAll() {
        List<SparePart> parts = webClient.get()
                .uri("/getall")
                .retrieve()
                .bodyToFlux(SparePart.class)
                .collectList()
                .block();

        return ResponseEntity.ok(parts);
    }

    @GetMapping("/allavailable/{available}")
    public ResponseEntity<List<SparePart>> getAvailable(@PathVariable("available") Boolean available) {
        List<SparePart> parts = webClient.get()
                .uri("/getbyavailability/{available}",available)
                .retrieve()
                .bodyToFlux(SparePart.class)
                .collectList()
                .block();

        return ResponseEntity.ok(parts);
    }

    @GetMapping("/allcat/{category}")
    public ResponseEntity<List<SparePart>> getCategory(@PathVariable("category") String category) {
        List<SparePart> parts = webClient.get()
                .uri("/getbycategory/{category}",category)
                .retrieve()
                .bodyToFlux(SparePart.class)
                .collectList()
                .block();

        return ResponseEntity.ok(parts);
    }

}
