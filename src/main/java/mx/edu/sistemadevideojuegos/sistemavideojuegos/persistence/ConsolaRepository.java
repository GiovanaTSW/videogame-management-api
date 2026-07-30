package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Console;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.ConsoleRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.ConsolaCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Consola;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.ConsolaMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ConsolaRepository implements ConsoleRepository {
    private final ConsolaCrudRepository crudRepository;
    private final ConsolaMapper mapper;

    public ConsolaRepository(ConsolaCrudRepository crudRepository, ConsolaMapper mapper) {
        this.crudRepository = crudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Console> getAll() {
        List<Console> result = new ArrayList<>();
        crudRepository.findAll().forEach(e -> result.add(mapper.toDomain(e)));
        return result;
    }

    @Override
    public Optional<Console> getById(Integer id) {
        return crudRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Console> getByModel(String model) {
        for (Consola entity : crudRepository.findAll()) {
            if (entity.getModelo() != null && entity.getModelo().equalsIgnoreCase(model)) {
                return Optional.of(mapper.toDomain(entity));
            }
        }
        return Optional.empty();
    }

    @Override
    public Console save(Console console) {
        Consola entity = mapper.toEntity(console);
        return mapper.toDomain(crudRepository.save(entity));
    }

    @Override
    public void delete(Integer consoleId) {
        crudRepository.deleteById(consoleId);
    }
}
