package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.Vehicle;
import com.pluralsight.dealership.repository.VehicleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }


    public List<Vehicle> getAllVehicles() {

        return vehicleRepository.findAll();
    }



    public Vehicle getVehicleByVin(int vin) {
        return vehicleRepository.findById(vin)
                .orElseThrow(() -> new RuntimeException("Vehicle with VIN " + vin + " not found"));
    }


    public  List<Vehicle> getVehiclesByPrice(
            BigDecimal minPrice,
            BigDecimal maxPrice) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : vehicleRepository.findAll()) {

            if (vehicle.getPrice().compareTo(minPrice) >= 0
                    && vehicle.getPrice().compareTo(maxPrice) <= 0) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByMakeModel(
            String make,
            String model) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle :vehicleRepository.findAll() ) {

            if (vehicle.getMake().toLowerCase()
                    .contains(make.trim().toLowerCase())
                    && vehicle.getModel().toLowerCase()
                    .contains(model.trim().toLowerCase())) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByYear(
            int minYear,
            int maxYear) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : vehicleRepository.findAll()) {

            if (vehicle.getYear() >= minYear
                    && vehicle.getYear() <= maxYear) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByColor(String color) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : vehicleRepository.findAll() ) {

            if (vehicle.getColor().equalsIgnoreCase(color.trim())) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByMileage(
            int minMileage,
            int maxMileage) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : vehicleRepository.findAll() ) {

            if (vehicle.getOdometer() >= minMileage
                    && vehicle.getOdometer() <= maxMileage) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByType(String vehicleType) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : vehicleRepository.findAll()  ) {

            if (vehicle.getVehicleType()
                    .equalsIgnoreCase(vehicleType.trim())) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void removeVehicle(int vin) {

        Vehicle vehicle = vehicleRepository.findById(vin)
                .orElseThrow(() -> new RuntimeException("Vehicle with VIN " + vin + " not found"));

        vehicleRepository.delete(vehicle);
    }

    public Vehicle updateVehicle(int vin, Vehicle request) {
        Vehicle vehicle = getVehicleByVin(vin);
        vehicle.setYear(request.getYear());
        vehicle.setMake(request.getMake());
        vehicle.setModel(request.getModel());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setColor(request.getColor());
        vehicle.setOdometer(request.getOdometer());
        vehicle.setPrice(request.getPrice());

        return vehicleRepository.save(vehicle);
    }
}
