
package com.sneider.crediya.infrastructure.drivenadapter.adapter;

import com.sneider.crediya.domain.model.Solicitante;
import com.sneider.crediya.domain.port.SolicitanteRepository;
import com.sneider.crediya.infrastructure.drivenadapter.jpa.SolicitanteEntity;
import com.sneider.crediya.infrastructure.drivenadapter.jpa.SolicitanteJpaRepository;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class SolicitanteRepositoryAdapter implements SolicitanteRepository {

    private final SolicitanteJpaRepository jpaRepository;

    public SolicitanteRepositoryAdapter(
            SolicitanteJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Solicitante guardar(Solicitante solicitante) {
        SolicitanteEntity entity = convertirAEntity(solicitante);

        SolicitanteEntity guardado = jpaRepository.save(entity);

        return convertirADominio(guardado);
    }

    @Override
    public boolean existePorCorreo(String correoElectronico) {
        return jpaRepository.existsByCorreoElectronico(correoElectronico);
    }

    @Override
    public Optional<Solicitante> buscarPorCorreo(String correoElectronico) {
        return jpaRepository.findByCorreoElectronico(correoElectronico)
                .map(this::convertirADominio);
    }

    private SolicitanteEntity convertirAEntity(Solicitante solicitante) {
        SolicitanteEntity entity = new SolicitanteEntity();

        entity.setNombres(solicitante.getNombres());
        entity.setApellidos(solicitante.getApellidos());
        entity.setFechaNacimiento(solicitante.getFechaNacimiento());
        entity.setDireccion(solicitante.getDireccion());
        entity.setTelefono(solicitante.getTelefono());
        entity.setCorreoElectronico(solicitante.getCorreoElectronico());
        entity.setSalarioBase(solicitante.getSalarioBase());

        return entity;
    }

    private Solicitante convertirADominio(SolicitanteEntity entity) {
        return new Solicitante(
                entity.getNombres(),
                entity.getApellidos(),
                entity.getFechaNacimiento(),
                entity.getDireccion(),
                entity.getTelefono(),
                entity.getCorreoElectronico(),
                entity.getSalarioBase()
        );
    }
}
