package org.acme;

import java.util.Optional;

import javax.enterprise.context.ApplicationScoped;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

@Readiness
@ApplicationScoped
public class BloqueHealthCheck implements HealthCheck {

    @ConfigProperty(name = "miportal.bloque.titulo")
    Optional<String> titulo;

    @Override
    public HealthCheckResponse call() {
        if (titulo.isPresent()) {
            return HealthCheckResponse.named("bloque-configurado")
                    .up()
                    .withData("titulo", titulo.get())
                    .build();
        }
        return HealthCheckResponse.named("bloque-configurado")
                .down()
                .withData("motivo", "miportal.bloque.titulo no esta en el ConfigMap")
                .build();
    }
}
