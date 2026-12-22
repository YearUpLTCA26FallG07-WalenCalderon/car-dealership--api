package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.Dealership;
import com.pluralsight.dealership.service.DealershipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dealerships")
public class DealershipController {
    private final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }

    @GetMapping
    public ResponseEntity<List<Dealership>> getAllDealerships() {
        return ResponseEntity.ok(dealershipService.getAllDealerships());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dealership> getDealershipById(@PathVariable("id") long id) {
        return ResponseEntity.ok(dealershipService.getDealershipById(id));
    }

    @PostMapping
    public Dealership createDealership(@RequestBody Dealership request) {
        return dealershipService.createDealership(request);
    }

    @PutMapping("/{id}")
    public Dealership updateDealership(@PathVariable("id") long id, @RequestBody Dealership request) {
        return dealershipService.updateDealership(id, request);
    }

    @DeleteMapping("/{id}")
    public boolean deleteDealership(@PathVariable("id") long id) {
        return Boolean.TRUE.equals(dealershipService.deleteDealership(id));
    }
}
