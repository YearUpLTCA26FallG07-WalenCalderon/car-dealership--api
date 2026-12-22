package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.SalesContract;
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
@RequestMapping("/sales-contracts")
public class SalesContractController {
    @GetMapping
    public List<SalesContract> getAllSalesContracts() {
        // TODO Listar los registros mediante el servicio.
        return null;
    }

    @GetMapping("/{id}")
    public SalesContract getSalesContractById(@PathVariable("id") long id) {
        // TODO Consultar el registro mediante el servicio.
        return null;
    }

    @PostMapping
    public SalesContract createSalesContract(@RequestBody SalesContract request) {
        // TODO Crear el registro mediante el servicio.
        return null;
    }

    @PutMapping("/{id}")
    public SalesContract updateSalesContract(@PathVariable("id") long id, @RequestBody SalesContract request) {
        // TODO Actualizar el registro mediante el servicio.
        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalesContract(@PathVariable("id") long id) {
        // TODO Eliminar el registro mediante el servicio.
        return null;
    }
}
