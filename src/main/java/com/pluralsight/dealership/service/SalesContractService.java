package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.SalesContract;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalesContractService {
    public List<SalesContract> getAllSalesContracts() {
        // TODO Listar los registros del repositorio.
        return null;
    }

    public SalesContract getSalesContractById(long id) {
        // TODO Buscar el registro por su identificador.
        return null;
    }

    public SalesContract createSalesContract(SalesContract request) {
        // TODO Guardar el registro.
        return null;
    }

    public SalesContract updateSalesContract(long id, SalesContract request) {
        // TODO Actualizar el registro mediante el repositorio.
        return null;
    }

    public Boolean deleteSalesContract(long id) {
        // TODO Eliminar el registro por su identificador.
        return null;
    }
}
