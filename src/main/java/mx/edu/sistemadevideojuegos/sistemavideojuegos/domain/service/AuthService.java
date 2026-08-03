package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client; // Tu clase entidad o modelo de Cliente
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.ClientRepository; // Tu repositorio
import mx.edu.sistemadevideojuegos.sistemavideojuegos.web.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final ClientRepository clientRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(ClientRepository clientRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.clientRepository = clientRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Optional<String> login(String email, String rawPassword) {
        // 1. Buscar el cliente en la BD por su correo
        Optional<Client> clientOptional = clientRepository.findByEmail(email);

        if (clientOptional.isPresent()) {
            Client client = clientOptional.get();

            // 2. Verificar si la contraseña en texto plano coincide con el hash BCrypt
            if (passwordEncoder.matches(rawPassword, client.getPassword())) {

                // 3. Extraer el rol (Asegurarse de que tenga prefijo "ROLE_")
                String role = client.getRole();
                if (role != null && !role.startsWith("ROLE_")) {
                    role = "ROLE_" + role.toUpperCase();
                }

                // 4. Generar el token pasando correo y rol
                String token = jwtUtil.generateToken(client.getEmail(), role);
                return Optional.of(token);
            }
        }

        // Si no existe o la contraseña no coincide
        return Optional.empty();
    }
}