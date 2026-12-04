package com.sneider.crediya.domain.port;

import com.sneider.crediya.domain.model.Solicitante;

import java.util.Optional;

public interface SolicitanteRepository {

    Solicitante guardar(Solicitante solicitante);

    boolean existePorCorreo(String correoElectronico);

    Optional<Solicitante> buscarPorCorreo(String correoElectronico);
}