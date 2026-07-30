package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> getAll() {
        return clientRepository.getAll();
    }

    public Optional<Client> getClientById(Integer id) {
        return clientRepository.getClientById(id);
    }

    public Optional<Client> getByEmail(String email) {
        return clientRepository.getByEmail(email);
    }

    public List<Client> getClientByName(String name) {
        return clientRepository.getClientByName(name);
    }

    public List<Client> getClientByLastName(String lastName) {
        return clientRepository.getClientByLastName(lastName);
    }

    public Client save(Client client) {
        return clientRepository.save(client);
    }

    public void delete(Integer id) {
        clientRepository.delete(id);
    }
}
