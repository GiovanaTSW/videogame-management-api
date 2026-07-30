package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.ClientRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.ClienteCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.ClienteMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ClienteRepository implements ClientRepository {
    private final ClienteCrudRepository crudRepository;
    private final ClienteMapper mapper;

    public ClienteRepository(ClienteCrudRepository crudRepository, ClienteMapper mapper) {
        this.crudRepository = crudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Client> getAll() {
        List<Client> result = new ArrayList<>();
        crudRepository.findAll().forEach(e -> result.add(mapper.toDomain(e)));
        return result;
    }

    @Override
    public Optional<Client> getClientById(Integer id) {
        return crudRepository.findById(id).map((mapper::toDomain));
    }

    @Override
    public Optional<Client> getByEmail(String email) {
        for (Cliente entity : crudRepository.findAll()) {
            if(entity.getCorreo() != null && entity.getCorreo().equalsIgnoreCase(email)) {
                return Optional.of(mapper.toDomain(entity));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Client> getClientByName(String name) {
        List<Client> result = new ArrayList<>();
        for (Cliente entity : crudRepository.findAll()) {
            if(entity.getNombre() != null && entity.getNombre().equalsIgnoreCase(name)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public List<Client> getClientByLastName(String lastName) {
        List<Client> result = new ArrayList<>();
        for (Cliente entity : crudRepository.findAll()) {
            if(entity.getApellido() != null && entity.getApellido().equalsIgnoreCase(lastName)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public Client save(Client client) {
        Cliente entity = mapper.toEntity(client);
        return mapper.toDomain(crudRepository.save(entity));
    }

    @Override
    public void delete(Integer id) {
        crudRepository.deleteById(id);
    }
}
