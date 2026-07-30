package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Genre;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.GenreRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.GeneroCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Genero;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.GeneroMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class GeneroRepository implements GenreRepository {

    private final GeneroCrudRepository crudRepository;
    private final GeneroMapper mapper;

    public GeneroRepository(GeneroCrudRepository crudRepository, GeneroMapper mapper) {
        this.crudRepository = crudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Genre> getAll() {
        List<Genre> result = new ArrayList<>();
        crudRepository.findAll().forEach(e -> result.add(mapper.toDomain(e)));
        return result;
    }

    @Override
    public Optional<Genre> getById(int genreId) {
        return crudRepository.findById(genreId).map(mapper::toDomain);
    }

    @Override
    public Optional<Genre> getByName(String genreName) {
        for (Genero entity : crudRepository.findAll()) {
            if (entity.getNombreGenero() != null && entity.getNombreGenero().equalsIgnoreCase(genreName)) {
                return Optional.of(mapper.toDomain(entity));
            }
        }
        return Optional.empty();
    }

    @Override
    public Genre save(Genre genre) {
        Genero entity = mapper.toEntity(genre);
        return mapper.toDomain(crudRepository.save(entity));
    }

    @Override
    public void delete(Integer genreId) {
        crudRepository.deleteById(genreId);
    }
}
