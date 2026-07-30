package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Console;

import java.util.List;
import java.util.Optional;

public interface ConsoleRepository {
    List<Console> getAll();
    Optional<Console> getById(Integer id);
    Optional<Console> getByModel(String model);
    Console save(Console console);
    void delete(Integer consoleId);
}
