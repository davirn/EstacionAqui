package com.estacionaqui.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/parking-lots")
@Tag(name = "Estacionamentos", description = "Gerenciamento de estacionamentos")
public class ParkingLotController {

    @GetMapping
    @Operation(summary = "Listar estacionamentos proximos")
    public ResponseEntity<?> findAll(
            @RequestParam(required = false) Double latitude,
            @RequestParam(required = false) Double longitude,
            @RequestParam(defaultValue = "5.0") Double radiusKm) {
        // TODO: injetar ParkingLotService
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalhes do estacionamento")
    public ResponseEntity<?> findById(@PathVariable UUID id) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/spots")
    @Operation(summary = "Mapa de vagas em tempo real")
    public ResponseEntity<?> getSpots(@PathVariable UUID id) {
        return ResponseEntity.ok().build();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OPERATOR','ADMIN')")
    @Operation(summary = "Cadastrar estacionamento")
    public ResponseEntity<?> create(@RequestBody Object request) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OPERATOR','ADMIN')")
    @Operation(summary = "Atualizar estacionamento")
    public ResponseEntity<?> update(@PathVariable UUID id, @RequestBody Object request) {
        return ResponseEntity.ok().build();
    }
}
