package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.LeaseContract;
import com.pluralsight.dealership.model.Vehicle;
import com.pluralsight.dealership.repository.LeaseContractRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaseContractService {
    private final LeaseContractRepository leaseContractRepository;
    private final VehicleService vehicleService;

    public LeaseContractService(LeaseContractRepository leaseContractRepository, VehicleService vehicleService) {
        this.leaseContractRepository = leaseContractRepository;
        this.vehicleService = vehicleService;
    }

    public List<LeaseContract> getAllLeaseContracts() {
        List<LeaseContract> contracts = leaseContractRepository.findAll();
        for (LeaseContract contract : contracts) {
            loadVehicle(contract);
        }
        return contracts;
    }

    public LeaseContract getLeaseContractById(long id) {
        LeaseContract contract = findContract(id);
        loadVehicle(contract);
        return contract;
    }

    public LeaseContract createLeaseContract(LeaseContract request) {
        return saveContract(new LeaseContract(), request);
    }

    public LeaseContract updateLeaseContract(long id, LeaseContract request) {
        return saveContract(findContract(id), request);
    }

    public Boolean deleteLeaseContract(long id) {
        leaseContractRepository.delete(findContract(id));
        return true;
    }

    private LeaseContract findContract(long id) {
        return leaseContractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract with ID " + id + " not found"));
    }

    private void loadVehicle(LeaseContract contract) {
        contract.setVehicleSold(vehicleService.getVehicleByVin(contract.getVin()));
    }

    private LeaseContract saveContract(LeaseContract contract, LeaseContract request) {
        Vehicle vehicle = vehicleService.getVehicleByVin(request.getVin());

        int vehicleAge = request.getDateTime().getYear() - vehicle.getYear();
        if (vehicleAge > 3) {
            throw new IllegalArgumentException("Vehicles older than 3 years cannot be leased.");
        }
        contract.setVin(vehicle.getVin());
        contract.setVehicleSold(vehicle);
        contract.setDateTime(request.getDateTime());
        contract.setName(request.getName());
        contract.setGmail(request.getGmail());

        return leaseContractRepository.save(contract);
    }
}
