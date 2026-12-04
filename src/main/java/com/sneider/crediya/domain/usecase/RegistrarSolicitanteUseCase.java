package com.sneider.crediya.domain.usecase;

import com.sneider.crediya.domain.model.Solicitante;
import com.sneider.crediya.domain.port.SolicitanteRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

public class RegistrarSolicitanteUseCase {

    private static final Logger log =
            LoggerFactory.getLogger(RegistrarSolicitanteUseCase.class);

    private final SolicitanteRepository solicitanteRepository;

    public RegistrarSolicitanteUseCase(
            SolicitanteRepository solicitanteRepository) {
        this.solicitanteRepository = solicitanteRepository;
    }

    @Transactional
    public Solicitante ejecutar(Solicitante solicitante) {

        log.info("Iniciando registro de solicitante");

        if (solicitanteRepository.existePorCorreo(
                solicitante.getCorreoElectronico())) {

            log.warn("Intento de registro con correo duplicado");

            throw new IllegalArgumentException(
                    "El correo electrónico ya está registrado");
        }

        Solicitante registrado = solicitanteRepository.guardar(solicitante);

        log.info("Solicitante registrado correctamente");

        return registrado;
    }
}