package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    List<Client> getAll();
    Client save(Client client); // Cambiado Purchase por Client
    Optional<Client> getByClientId(Integer clientId); // Cambiado Optional<Purchase> por Optional<Client>
}
