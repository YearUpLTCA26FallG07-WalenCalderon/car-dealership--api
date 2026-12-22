package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.LeaseContract;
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
@RequestMapping("/lease-contracts")
public class LeaseContractController {
    @GetMapping
    public List<LeaseContract> getAllLeaseContracts() {
        // TODO Listar los registros mediante el servicio.
        return null;
    }

    @GetMapping("/{id}")
    public LeaseContract getLeaseContractById(@PathVariable("id") long id) {
        // TODO Consultar el registro mediante el servicio.
        return null;
    }

    @PostMapping
    public LeaseContract createLeaseContract(@RequestBody LeaseContract request) {
        // TODO Crear el registro mediante el servicio.
        return null;
    }

    @PutMapping("/{id}")
    public LeaseContract updateLeaseContract(@PathVariable("id") long id, @RequestBody LeaseContract request) {
        // TODO Actualizar el registro mediante el servicio.
        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLeaseContract(@PathVariable("id") long id) {
        // TODO Eliminar el registro mediante el servicio.
        return null;
    }
}
