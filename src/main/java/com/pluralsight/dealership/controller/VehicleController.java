package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.Vehicle;
import com.pluralsight.dealership.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/{vin}")
    public Vehicle getVehicleByVin(@PathVariable("vin") int vin) {
        return vehicleService.getVehicleByVin(vin);
    }

    @PostMapping
    public Vehicle createVehicle(@RequestBody Vehicle request) {
        vehicleService.addVehicle(request);
        return request;
    }

    @PutMapping("/{vin}")
    public Vehicle updateVehicle(@PathVariable("vin") int vin, @RequestBody Vehicle request) {
        return vehicleService.updateVehicle(vin, request);
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable("vin") int vin) {
        vehicleService.removeVehicle(vin);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filters/price")
    public List<Vehicle> getVehiclesByPrice(@RequestParam("minPrice") BigDecimal minPrice, @RequestParam("maxPrice") BigDecimal maxPrice) {
        return vehicleService.getVehiclesByPrice(minPrice, maxPrice);
    }

    @GetMapping("/filters/make-model")
    public List<Vehicle> getVehiclesByMakeModel(@RequestParam("make") String make, @RequestParam("model") String model) {
        return vehicleService.getVehiclesByMakeModel(make, model);
    }

    @GetMapping("/filters/year")
    public List<Vehicle> getVehiclesByYear(@RequestParam("minYear") int minYear, @RequestParam("maxYear") int maxYear) {
        return vehicleService.getVehiclesByYear(minYear, maxYear);
    }

    @GetMapping("/filters/color")
    public List<Vehicle> getVehiclesByColor(@RequestParam("color") String color) {
        return vehicleService.getVehiclesByColor(color);
    }

    @GetMapping("/filters/mileage")
    public List<Vehicle> getVehiclesByMileage(@RequestParam("minMileage") int minMileage, @RequestParam("maxMileage") int maxMileage) {
        return vehicleService.getVehiclesByMileage(minMileage, maxMileage);
    }

    @GetMapping("/filters/type")
    public List<Vehicle> getVehiclesByType(@RequestParam("vehicleType") String vehicleType) {
        return vehicleService.getVehiclesByType(vehicleType);
    }
}
