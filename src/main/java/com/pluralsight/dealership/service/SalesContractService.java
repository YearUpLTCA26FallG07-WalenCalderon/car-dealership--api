package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.SalesContract;
import com.pluralsight.dealership.model.Vehicle;
import com.pluralsight.dealership.repository.SalesContractRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalesContractService {
    private final SalesContractRepository salesContractRepository;
    private final VehicleService vehicleService;

    public SalesContractService(SalesContractRepository salesContractRepository, VehicleService vehicleService) {
        this.salesContractRepository = salesContractRepository;
        this.vehicleService = vehicleService;
    }

    public List<SalesContract> getAllSalesContracts() {
        List<SalesContract> contracts = salesContractRepository.findAll();
        for (SalesContract contract : contracts) {
            loadVehicle(contract);
        }
        return contracts;
    }

    public SalesContract getSalesContractById(long id) {
        SalesContract contract = findContract(id);
        loadVehicle(contract);
        return contract;
    }

    public SalesContract createSalesContract(SalesContract request) {
        Vehicle vehicle = vehicleService.getVehicleByVin(request.getVin());
        SalesContract contract = new SalesContract(
                request.getDateTime(), request.getName(), request.getGmail(),
                vehicle, request.isFinanced());
        contract.setVin(vehicle.getVin());
        return salesContractRepository.save(contract);
    }

    public SalesContract updateSalesContract(long id, SalesContract request) {
        return saveContract(findContract(id), request);
    }

    public Boolean deleteSalesContract(long id) {
        salesContractRepository.delete(findContract(id));
        return true;
    }

    private SalesContract findContract(long id) {
        return salesContractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract with ID " + id + " not found"));
    }

    private void loadVehicle(SalesContract contract) {
        contract.setVehicleSold(vehicleService.getVehicleByVin(contract.getVin()));
    }

    private SalesContract saveContract(SalesContract contract, SalesContract request) {
        Vehicle vehicle = vehicleService.getVehicleByVin(request.getVin());

        contract.setVin(vehicle.getVin());
        contract.setVehicleSold(vehicle);
        contract.setDateTime(request.getDateTime());
        contract.setName(request.getName());
        contract.setGmail(request.getGmail());
        contract.setFinanced(request.isFinanced());

        return salesContractRepository.save(contract);
    }
}
