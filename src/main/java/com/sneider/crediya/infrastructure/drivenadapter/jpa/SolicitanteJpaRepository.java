
package com.sneider.crediya.infrastructure.drivenadapter.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SolicitanteJpaRepository
        extends JpaRepository<SolicitanteEntity, Long> {

    boolean existsByCorreoElectronico(String correoElectronico);

    Optional<SolicitanteEntity> findByCorreoElectronico(
            String correoElectronico);
}
