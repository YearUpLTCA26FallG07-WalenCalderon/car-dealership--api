package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.LeaseContract;
import com.pluralsight.dealership.service.LeaseContractService;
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
@RequestMapping("/lease-contracts")
public class LeaseContractController {
    private final LeaseContractService leaseContractService;

    public LeaseContractController(LeaseContractService leaseContractService) {
        this.leaseContractService = leaseContractService;
    }

    @GetMapping
    public List<LeaseContract> getAllLeaseContracts() {
        return leaseContractService.getAllLeaseContracts();
    }

    @GetMapping("/{id}")
    public LeaseContract getLeaseContractById(@PathVariable("id") long id) {
        return leaseContractService.getLeaseContractById(id);
    }

    @PostMapping
    public LeaseContract createLeaseContract(@RequestBody LeaseContract request) {
        return leaseContractService.createLeaseContract(request);
    }

    @PutMapping("/{id}")
    public LeaseContract updateLeaseContract(@PathVariable("id") long id, @RequestBody LeaseContract request) {
        return leaseContractService.updateLeaseContract(id, request);
    }

    @DeleteMapping("/{id}")
    public Boolean deleteLeaseContract(@PathVariable("id") long id) {
        return leaseContractService.deleteLeaseContract(id);
    }
}
