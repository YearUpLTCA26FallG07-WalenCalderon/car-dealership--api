package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.Dealership;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealershipService {
    public List<Dealership> getAllDealerships() {
        // TODO Listar los registros del repositorio.
        return null;
    }

    public Dealership getDealershipById(long id) {
        // TODO Buscar el registro por su identificador.
        return null;
    }

    public Dealership createDealership(Dealership request) {
        // TODO Guardar el registro.
        return null;
    }

    public Dealership updateDealership(long id, Dealership request) {
        // TODO Actualizar el registro mediante el repositorio.
        return null;
    }

    public Boolean deleteDealership(long id) {
        // TODO Eliminar el registro por su identificador.
        return null;
    }
}
