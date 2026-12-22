package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.Dealership;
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
    @GetMapping
    public List<Dealership> getAllDealerships() {
        // TODO Listar los registros mediante el servicio.
        return null;
    }

    @GetMapping("/{id}")
    public Dealership getDealershipById(@PathVariable("id") long id) {
        // TODO Consultar el registro mediante el servicio.
        return null;
    }

    @PostMapping
    public Dealership createDealership(@RequestBody Dealership request) {
        // TODO Crear el registro mediante el servicio.
        return null;
    }

    @PutMapping("/{id}")
    public Dealership updateDealership(@PathVariable("id") long id, @RequestBody Dealership request) {
        // TODO Actualizar el registro mediante el servicio.
        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDealership(@PathVariable("id") long id) {
        // TODO Eliminar el registro mediante el servicio.
        return null;
    }
}
