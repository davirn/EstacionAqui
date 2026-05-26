package com.estacionaqui.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reservations")
@Tag(name = "Reservas", description = "Gerenciamento de reservas de vagas")
public class ReservationController {

    @PostMapping
    @Operation(summary = "Criar reserva")
    public ResponseEntity<?> create(@RequestBody Object request) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    @Operation(summary = "Minhas reservas")
    public ResponseEntity<?> findMyReservations() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalhes da reserva")
    public ResponseEntity<?> findById(@PathVariable UUID id) {
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/cancel")
    @Operation(summary = "Cancelar reserva")
    public ResponseEntity<?> cancel(@PathVariable UUID id, @RequestParam(required = false) String reason) {
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/checkin")
    @Operation(summary = "Realizar check-in")
    public ResponseEntity<?> checkin(@PathVariable UUID id) {
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/checkout")
    @Operation(summary = "Realizar check-out")
    public ResponseEntity<?> checkout(@PathVariable UUID id) {
        return ResponseEntity.ok().build();
    }
}
