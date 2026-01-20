package med.voll.krakendevcl.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal que inicia la aplicación Spring Boot.
 * 
 * @SpringBootApplication: Es una anotación compuesta que incluye:
 *                         - @Configuration: Permite registrar beans extra en el
 *                         contexto o importar otras clases de configuración.
 *                         - @EnableAutoConfiguration: Habilita el mecanismo de
 *                         autoconfiguración de Spring Boot basado en las
 *                         dependencias del classpath.
 *                         - @ComponentScan: Escanea el paquete actual y sus
 *                         subpaquetes en busca de componentes
 *                         (@Component, @Service, @Controller, etc.).
 */
@SpringBootApplication
public class ApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

}
