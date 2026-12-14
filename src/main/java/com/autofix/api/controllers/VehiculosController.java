package com.autofix.api.controllers;

import com.autofix.application.services.VehiculoService;
import com.autofix.domain.entities.Vehiculo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Vehiculos")
public class VehiculosController {

    private final VehiculoService service;

    public VehiculosController(VehiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vehiculo> obtenerTodos() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Integer id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo nuevo = service.registrar(vehiculo);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}