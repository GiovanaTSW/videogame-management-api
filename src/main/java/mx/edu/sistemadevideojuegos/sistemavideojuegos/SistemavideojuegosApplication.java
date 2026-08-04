package mx.edu.sistemadevideojuegos.sistemavideojuegos;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		info = @Info(
				title = "API Videogame System",
				version = "1.0.0",
				description = "### System of a Videogame shop"
		),
		security = @SecurityRequirement(name = "Authenticator of Token")
)

@SpringBootApplication
public class SistemavideojuegosApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemavideojuegosApplication.class, args);
	}

}
