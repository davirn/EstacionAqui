package com.estacionaqui.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Autenticacao", description = "Endpoints de autenticacao e autorizacao")
public class AuthController {

    @PostMapping("/register")
    @Operation(summary = "Registrar novo usuario")
    public ResponseEntity<?> register(@RequestBody Object request) {
        // TODO: injetar AuthService e implementar logica
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    @Operation(summary = "Login")
    public ResponseEntity<?> login(@RequestBody Object request) {
        // TODO: injetar AuthService e implementar logica
        return ResponseEntity.ok().build();
    }

    @PostMapping("/refresh")
    @Operation(summary = "Renovar token")
    public ResponseEntity<?> refresh(@RequestParam String refreshToken) {
        return ResponseEntity.ok().build();
    }

    @PostMapping("/forgot-password")
    @Operation(summary = "Esqueci minha senha")
    public ResponseEntity<Void> forgotPassword(@RequestParam String email) {
        return ResponseEntity.ok().build();
    }
}
