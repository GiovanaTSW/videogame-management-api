package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Genre;

import java.util.List;
import java.util.Optional;

public interface GenreRepository {
    List<Genre> getAll();
    Optional<Genre> getById(int genreId);
    Optional<Genre> getByName(String genreName);
    Genre save(Genre genre);
    void delete(Integer genreId);
}
