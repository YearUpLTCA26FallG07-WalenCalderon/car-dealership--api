package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.LeaseContract;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaseContractService {
    public List<LeaseContract> getAllLeaseContracts() {
        // TODO Listar los registros del repositorio.
        return null;
    }

    public LeaseContract getLeaseContractById(long id) {
        // TODO Buscar el registro por su identificador.
        return null;
    }

    public LeaseContract createLeaseContract(LeaseContract request) {
        // TODO Guardar el registro.
        return null;
    }

    public LeaseContract updateLeaseContract(long id, LeaseContract request) {
        // TODO Actualizar el registro mediante el repositorio.
        return null;
    }

    public Boolean deleteLeaseContract(long id) {
        // TODO Eliminar el registro por su identificador.
        return null;
    }
}
