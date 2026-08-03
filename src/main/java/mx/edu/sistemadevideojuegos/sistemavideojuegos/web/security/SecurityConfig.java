package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity // Permite usar @PreAuthorize("hasRole('ADMIN')") en tus controllers si prefieres
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // 1. Endpoints públicos (Login y documentación de Swagger)
                        .requestMatchers("/auth/login", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()

                        // 2. Solo ADMIN puede crear o eliminar entidades (Videojuegos, Consolas, Desarrolladores, etc.)
                        .requestMatchers(HttpMethod.POST, "/videogames/**", "/consoles/**", "/developers/**", "/genres/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/**").hasRole("ADMIN")

                        // 3. Tantos usuarios (USER) como administradores (ADMIN) pueden consultar (GET)
                        .requestMatchers(HttpMethod.GET, "/videogames/**", "/consoles/**", "/developers/**", "/genres/**").hasAnyRole("USER", "ADMIN")

                        // 4. Gestión de Clientes y Compras
                        .requestMatchers("/purchases/**", "/purchase-details/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/clients/**").hasRole("ADMIN")

                        // Cualquier otra petición requiere estar autenticado
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}