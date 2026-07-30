package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Genre;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<Genre> getAll() {
        return genreRepository.getAll();
    }

    public Optional<Genre> getById(int genreId) {
        return genreRepository.getById(genreId);
    }

    public Optional<Genre> getByName(String genreName) {
        return genreRepository.getByName(genreName);
    }

    public Genre save(Genre genre) {
        return genreRepository.save(genre);
    }

    public void delete(Integer genreId) {
        genreRepository.delete(genreId);
    }
}
