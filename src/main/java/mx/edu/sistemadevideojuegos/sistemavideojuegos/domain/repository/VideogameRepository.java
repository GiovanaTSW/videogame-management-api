package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Videogame;

import java.util.List;
import java.util.Optional;

public interface VideogameRepository {
    List<Videogame> getAll();
    Optional<Videogame> getById(int videogameId);
    Optional<Videogame> getByName(String videogameName);
    List<Videogame> getByDeveloper(int developerId);
    List<Videogame> getByGenre(int genreId);
    List<Videogame> getByConsole(int consoleId);
    Videogame save(Videogame videogame);
    void delete(Integer videogameId);
}
