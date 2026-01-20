package med.voll.krakendevcl.api.infra.springdoc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Configuración de la documentación de la API utilizando SpringDoc / Swagger
 * UI.
 * Define la información general de la API y los esquemas de seguridad.
 */
@Configuration
public class SpringDocConfiguration {

    /**
     * Configura el componente OpenAPI personalizado.
     * Define el esquema de seguridad "bearer-key" para usar tokens JWT en las
     * solicitudes protegidas.
     * También establece la información general de la API (título, descripción,
     * contacto, licencia).
     *
     * @return Objeto OpenAPI configurado con los componentes de seguridad e
     *         información.
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes("bearer-key",
                                new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer")
                                        .bearerFormat("JWT")))

                .info(new Info()
                        .title("Voll.med API")
                        .description(
                                "API Rest de la aplicación Voll.med, que contiene las funcionalidades CRUD de médicos y de pacientes, además de reserva y cancelamiento de consultas")
                        .contact(new Contact()
                                .name("Equipo Backend")
                                .email("krakendevcl@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://github.com/KrakenDevCL")));

    }
}
