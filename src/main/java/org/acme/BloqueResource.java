package org.acme;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path("/api/bloque")
public class BloqueResource {

    @ConfigProperty(name = "miportal.bloque.titulo", defaultValue = "Bloque sin configurar")
    String titulo;

    @ConfigProperty(name = "miportal.bloque.mensaje", defaultValue = "Define las propiedades miportal.bloque.* en el ConfigMap")
    String mensaje;

    @ConfigProperty(name = "miportal.bloque.color", defaultValue = "#00A1E2")
    String color;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String obtener() {
        return "{\"titulo\":\"" + escape(titulo)
             + "\",\"mensaje\":\"" + escape(mensaje)
             + "\",\"color\":\"" + escape(color) + "\"}";
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
