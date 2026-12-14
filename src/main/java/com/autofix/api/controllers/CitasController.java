package com.autofix.api.controllers;

import com.autofix.application.services.CitaService;
import com.autofix.domain.entities.Cita;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/Citas")
public class CitasController {

    private final CitaService service;

    public CitasController(CitaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cita> obtenerTodas() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Cita cita) {
        try {
            Cita nueva = service.registrar(cita);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "mensaje", "Cita registrada correctamente",
                "id", nueva.getIdCita()
            ));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("No se pudo registrar la cita. Verifique los datos y la disponibilidad.");
        }
    }
}