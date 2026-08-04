package mx.edu.sistemadevideojuegos.sistemavideojuegos;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		info = @Info(
				title = "API Sistema de Videojuego",
				version = "1.0.0",
				description = "### Sistema de una tienda de videojuegos"
		),
		security = @SecurityRequirement(name = "Autenticación de la API")
)

@SpringBootApplication
public class SistemavideojuegosApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemavideojuegosApplication.class, args);
	}

}
