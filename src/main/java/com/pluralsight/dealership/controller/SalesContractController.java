package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.SalesContract;
import com.pluralsight.dealership.service.SalesContractService;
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
@RequestMapping("/sales-contracts")
public class SalesContractController {

    private final SalesContractService salesContractService;

    public SalesContractController(SalesContractService salesContractService) {
        this.salesContractService = salesContractService;
    }

    @GetMapping
    public List<SalesContract> getAllSalesContracts() {
        return salesContractService.getAllSalesContracts();
    }

    @GetMapping("/{id}")
    public SalesContract getSalesContractById(@PathVariable("id") long id) {
        return salesContractService.getSalesContractById(id);
    }

    @PostMapping
    public SalesContract createSalesContract(@RequestBody SalesContract request) {
        return salesContractService.createSalesContract(request);
    }

    @PutMapping("/{id}")
    public SalesContract updateSalesContract(@PathVariable("id") long id, @RequestBody SalesContract request) {
        return salesContractService.updateSalesContract(id, request);
    }

    @DeleteMapping("/{id}")
    public boolean deleteSalesContract(@PathVariable("id") long id) {
        return Boolean.TRUE.equals(salesContractService.deleteSalesContract(id));
    }
}
