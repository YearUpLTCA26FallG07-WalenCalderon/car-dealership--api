package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.Dealership;
import com.pluralsight.dealership.model.Vehicle;
import com.pluralsight.dealership.repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealershipService {
    private DealershipRepository dealershipRepository;

    public List<Dealership> getAllDealerships() {
        return dealershipRepository.findAll();
    }

    public Dealership getDealershipById(long id) {
        return dealershipRepository.findById(id).orElseThrow(() -> new RuntimeException("Dealership with ID " + id + " not found"));
    }

    public Dealership createDealership(Dealership request) {
        return dealershipRepository.save(request);
    }

    public Dealership updateDealership(long id, Dealership request) {
        Dealership dealership = getDealershipById(id);
        dealership.setName(request.getName());
        dealership.setAddress(request.getAddress());
        dealership.setPhone(request.getPhone());
        return dealershipRepository.save(dealership);
    }

    public Boolean deleteDealership(long id) {
        Dealership dealership = getDealershipById(id);
        dealershipRepository.delete(dealership);
        return true;
    }
}
