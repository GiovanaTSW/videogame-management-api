package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Videogame;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.VideogameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VideogameService {
    private final VideogameRepository videogameRepository;

    public VideogameService(VideogameRepository videogameRepository) {
        this.videogameRepository = videogameRepository;
    }

    public List<Videogame> getAll() {
        return videogameRepository.getAll();
    }

    public Optional<Videogame> getById(int videogameId) {
        return videogameRepository.getById(videogameId);
    }

    public Optional<Videogame> getByName(String videogameName) {
        return videogameRepository.getByName(videogameName);
    }

    public List<Videogame> getByDeveloper(int developerId) {
        return videogameRepository.getByDeveloper(developerId);
    }

    public List<Videogame> getByGenre(int genreId) {
        return videogameRepository.getByGenre(genreId);
    }

    public List<Videogame> getByConsole(int consoleId) {
        return videogameRepository.getByConsole(consoleId);
    }

    public Videogame save(Videogame videogame) {
        return videogameRepository.save(videogame);
    }

    public void delete(Integer videogameId) {
        videogameRepository.delete(videogameId);
    }
}
