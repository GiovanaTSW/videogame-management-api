package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Developer;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.DeveloperRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.DesarrolladoraCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Desarrolladora;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.DesarrolladorMapper;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DesarrolladoraRepository implements DeveloperRepository {

    private final DesarrolladoraCrudRepository crudRepository;
    private final DesarrolladorMapper mapper;

    public DesarrolladoraRepository(DesarrolladoraCrudRepository crudRepository, DesarrolladorMapper mapper) {
        this.crudRepository = crudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Developer> getAll() {
        List<Developer> result = new ArrayList<>();
        crudRepository.findAll().forEach(e -> result.add(mapper.toDomain(e)));
        return result;
    }

    @Override
    public Optional<Developer> getById(int developerId) {
        return crudRepository.findById(developerId).map(mapper::toDomain);
    }

    @Override
    public Optional<Developer> getByName(String name) {
        for (Desarrolladora entity : crudRepository.findAll()) {
            if (entity.getNombre() != null && entity.getNombre().equalsIgnoreCase(name)) {
                return Optional.of(mapper.toDomain(entity));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Developer> getByFoundationYear(int foundationYear) {
        List<Developer> result = new ArrayList<>();
        for (Desarrolladora entity : crudRepository.findAll()) {
            if (entity.getAnioFundacion() != null && entity.getAnioFundacion() == foundationYear) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public Developer save(Developer developer) {
        Desarrolladora entity = mapper.toEntity(developer);
        return mapper.toDomain(crudRepository.save(entity));
    }

    @Override
    public void delete(Integer developerId) {
        crudRepository.deleteById(developerId);
    }
}
