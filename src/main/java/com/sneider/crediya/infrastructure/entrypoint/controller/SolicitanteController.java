package com.sneider.crediya.infrastructure.entrypoint.controller;

import com.sneider.crediya.domain.model.Solicitante;
import com.sneider.crediya.domain.usecase.RegistrarSolicitanteUseCase;
import com.sneider.crediya.infrastructure.entrypoint.dto.RegistrarSolicitanteRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/usuarios")
public class SolicitanteController {

    private final RegistrarSolicitanteUseCase registrarSolicitanteUseCase;

    public SolicitanteController(
            RegistrarSolicitanteUseCase registrarSolicitanteUseCase) {
        this.registrarSolicitanteUseCase = registrarSolicitanteUseCase;
    }

    @PostMapping
    public ResponseEntity<String> registrar(
            @Valid @RequestBody RegistrarSolicitanteRequest request) {

        Solicitante solicitante = new Solicitante(
                request.getNombres(),
                request.getApellidos(),
                request.getFechaNacimiento(),
                request.getDireccion(),
                request.getTelefono(),
                request.getCorreoElectronico(),
                request.getSalarioBase()
        );

        registrarSolicitanteUseCase.ejecutar(solicitante);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Solicitante registrado correctamente");
    }
}