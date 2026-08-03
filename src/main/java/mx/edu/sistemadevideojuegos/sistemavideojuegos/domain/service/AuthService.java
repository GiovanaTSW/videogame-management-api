package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.ClientRepository;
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
        Optional<Client> clientOptional = clientRepository.getByEmail(email);

        if (clientOptional.isPresent()) {
            Client client = clientOptional.get();

            if (passwordEncoder.matches(rawPassword, client.getPassword())) {

                String role = client.getRole();
                if (role != null && !role.startsWith("ROLE_")) {
                    role = "ROLE_" + role.toUpperCase();
                }

                String token = jwtUtil.generateToken(client.getEmail(), role);
                return Optional.of(token);
            }
        }

        return Optional.empty();
    }
}