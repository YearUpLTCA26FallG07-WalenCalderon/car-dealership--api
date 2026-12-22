package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.Vehicle;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class VehicleService {
    // TODO Conectar el inventario de estos métodos con VehicleRepository.
    public ResponseEntity<Vehicle> getAllVehicles() {
        return null;  //todo return managin it with repository
    }


    public Vehicle getVehicleByVin(int vin) {
        for (Vehicle vehicle : inventory) {
            if (vehicle.getVin() == vin) {
                return vehicle;
            }
        }
        return null;
    }


    public List<Vehicle> getVehiclesByPrice(
            BigDecimal minPrice,
            BigDecimal maxPrice) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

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

        for (Vehicle vehicle : inventory) {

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

        for (Vehicle vehicle : inventory) {

            if (vehicle.getYear() >= minYear
                    && vehicle.getYear() <= maxYear) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByColor(String color) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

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

        for (Vehicle vehicle : inventory) {

            if (vehicle.getOdometer() >= minMileage
                    && vehicle.getOdometer() <= maxMileage) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByType(String vehicleType) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

            if (vehicle.getVehicleType()
                    .equalsIgnoreCase(vehicleType.trim())) {

                results.add(vehicle);
            }
        }

        return results;
    }

    public void addVehicle(Vehicle vehicle) {
        inventory.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        inventory.remove(vehicle);
    }

    public Vehicle updateVehicle(int vin, Vehicle request) {
        // TODO Actualizar el registro mediante el repositorio.
        return null;
    }
}
