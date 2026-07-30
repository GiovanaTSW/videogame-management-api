package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    List<Client> getAll();
    Optional<Client> getClientById(Integer id);
    Optional<Client> getByEmail(String email);
    List<Client> getClientByName(String name);
    List<Client> getClientByLastName(String lastName);
    Client save(Client client);
    void delete(Integer id);

}
