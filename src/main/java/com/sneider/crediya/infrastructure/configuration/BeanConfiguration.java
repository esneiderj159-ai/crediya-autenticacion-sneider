
package com.sneider.crediya.infrastructure.configuration;

import com.sneider.crediya.domain.port.SolicitanteRepository;
import com.sneider.crediya.domain.usecase.RegistrarSolicitanteUseCase;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public RegistrarSolicitanteUseCase registrarSolicitanteUseCase(
            SolicitanteRepository solicitanteRepository) {

        return new RegistrarSolicitanteUseCase(solicitanteRepository);
    }
}
