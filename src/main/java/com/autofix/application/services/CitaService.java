package com.autofix.application.services;

import com.autofix.domain.entities.Cita;
import com.autofix.infrastructure.repositories.CitaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaService {

    private final CitaRepository repository;

    public CitaService(CitaRepository repository) {
        this.repository = repository;
    }

    public List<Cita> listar() {
        return repository.findAll();
    }

    public Cita registrar(Cita cita) {
        if (cita.getFechaInicio() == null || cita.getFechaFin() == null) {
            throw new IllegalArgumentException("Debe especificar la fecha de inicio y fin de la cita");
        }
        if (cita.getFechaInicio().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha de la cita no puede ser pasada");
        }
        if (!cita.getFechaFin().isAfter(cita.getFechaInicio())) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la hora de inicio");
        }
        cita.setEstado("PENDIENTE");
        return repository.save(cita);
    }
}