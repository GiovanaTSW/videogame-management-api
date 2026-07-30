package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Videogame;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.VideogameRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.ConsolaCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.DesarrolladoraCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.GeneroCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.VideojuegoCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Videojuego;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.VideojuegoMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class VideojuegoRepository implements VideogameRepository {

    private final VideojuegoCrudRepository crudRepository;
    private final DesarrolladoraCrudRepository desarrolladoraCrudRepository;
    private final GeneroCrudRepository generoCrudRepository;
    private final ConsolaCrudRepository consolaCrudRepository;
    private final VideojuegoMapper mapper;

    public VideojuegoRepository(VideojuegoCrudRepository crudRepository,
                                DesarrolladoraCrudRepository desarrolladoraCrudRepository,
                                GeneroCrudRepository generoCrudRepository,
                                ConsolaCrudRepository consolaCrudRepository,
                                VideojuegoMapper mapper) {
        this.crudRepository = crudRepository;
        this.desarrolladoraCrudRepository = desarrolladoraCrudRepository;
        this.generoCrudRepository = generoCrudRepository;
        this.consolaCrudRepository = consolaCrudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Videogame> getAll() {
        List<Videogame> result = new ArrayList<>();
        crudRepository.findAll().forEach(e -> result.add(mapper.toDomain(e)));
        return result;
    }

    @Override
    public Optional<Videogame> getById(int videogameId) {
        return crudRepository.findById(videogameId).map(mapper::toDomain);
    }

    @Override
    public Optional<Videogame> getByName(String videogameName) {
        for (Videojuego entity : crudRepository.findAll()) {
            if (entity.getNombre() != null && entity.getNombre().equalsIgnoreCase(videogameName)) {
                return Optional.of(mapper.toDomain(entity));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Videogame> getByDeveloper(int developerId) {
        List<Videogame> result = new ArrayList<>();
        for (Videojuego entity : crudRepository.findAll()) {
            if (entity.getDesarrolladora() != null && entity.getDesarrolladora().getId().equals(developerId)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public List<Videogame> getByGenre(int genreId) {
        List<Videogame> result = new ArrayList<>();
        for (Videojuego entity : crudRepository.findAll()) {
            if (entity.getGenero() != null && entity.getGenero().getGeneroId().equals(genreId)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public List<Videogame> getByConsole(int consoleId) {
        List<Videogame> result = new ArrayList<>();
        for (Videojuego entity : crudRepository.findAll()) {
            if (entity.getConsola() != null && entity.getConsola().getConsolaId().equals(consoleId)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public Videogame save(Videogame videogame) {
        Videojuego entity = mapper.toEntity(videogame);

        desarrolladoraCrudRepository.findById(videogame.getDeveloperId()).ifPresent(entity::setDesarrolladora);
        generoCrudRepository.findById(videogame.getGenreId()).ifPresent(entity::setGenero);
        consolaCrudRepository.findById(videogame.getConsoleId()).ifPresent(entity::setConsola);

        return mapper.toDomain(crudRepository.save(entity));
    }

    @Override
    public void delete(Integer videogameId) {
        crudRepository.deleteById(videogameId);
    }
}
