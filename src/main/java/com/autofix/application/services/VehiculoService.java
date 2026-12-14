package com.autofix.application.services;

import com.autofix.domain.entities.Vehiculo;
import com.autofix.infrastructure.repositories.VehiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {

    private final VehiculoRepository repository;

    public VehiculoService(VehiculoRepository repository) {
        this.repository = repository;
    }

    public List<Vehiculo> listar() {
        return repository.findAll();
    }

    public Optional<Vehiculo> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Vehiculo registrar(Vehiculo vehiculo) {
        if (vehiculo.getPlaca() == null || vehiculo.getPlaca().isBlank()) {
            throw new IllegalArgumentException("Debe ingresar la placa del vehiculo");
        }
        if (vehiculo.getPropietarioNombres() == null || vehiculo.getPropietarioNombres().isBlank()) {
            throw new IllegalArgumentException("Debe ingresar los nombres del propietario");
        }
        vehiculo.setEstado(true);
        return repository.save(vehiculo);
    }
}