package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.Vehicle;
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
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        // TODO Listar los registros mediante el servicio.
        return null;
    }

    @GetMapping("/{vin}")
    public Vehicle getVehicleByVin(@PathVariable("vin") int vin) {
        // TODO Consultar el registro mediante el servicio.
        return null;
    }

    @PostMapping
    public Vehicle createVehicle(@RequestBody Vehicle request) {
        // TODO Crear el registro mediante el servicio.
        return null;
    }

    @PutMapping("/{vin}")
    public Vehicle updateVehicle(@PathVariable("vin") int vin, @RequestBody Vehicle request) {
        // TODO Actualizar el registro mediante el servicio.
        return null;
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable("vin") int vin) {
        // TODO Eliminar el registro mediante el servicio.
        return null;
    }

    @GetMapping("/filters/price")
    public List<Vehicle> getVehiclesByPrice(@RequestParam("minPrice") BigDecimal minPrice, @RequestParam("maxPrice") BigDecimal maxPrice) {
        // TODO Aplicar este filtro mediante VehicleService.
        return null;
    }

    @GetMapping("/filters/make-model")
    public List<Vehicle> getVehiclesByMakeModel(@RequestParam("make") String make, @RequestParam("model") String model) {
        // TODO Aplicar este filtro mediante VehicleService.
        return null;
    }

    @GetMapping("/filters/year")
    public List<Vehicle> getVehiclesByYear(@RequestParam("minYear") int minYear, @RequestParam("maxYear") int maxYear) {
        // TODO Aplicar este filtro mediante VehicleService.
        return null;
    }

    @GetMapping("/filters/color")
    public List<Vehicle> getVehiclesByColor(@RequestParam("color") String color) {
        // TODO Aplicar este filtro mediante VehicleService.
        return null;
    }

    @GetMapping("/filters/mileage")
    public List<Vehicle> getVehiclesByMileage(@RequestParam("minMileage") int minMileage, @RequestParam("maxMileage") int maxMileage) {
        // TODO Aplicar este filtro mediante VehicleService.
        return null;
    }

    @GetMapping("/filters/type")
    public List<Vehicle> getVehiclesByType(@RequestParam("vehicleType") String vehicleType) {
        // TODO Aplicar este filtro mediante VehicleService.
        return null;
    }
}
