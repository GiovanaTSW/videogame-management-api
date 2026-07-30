package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Developer;

import java.util.List;
import java.util.Optional;

public interface DeveloperRepository {
    List<Developer> getAll();
    Optional<Developer> getById(int developerId);
    Optional<Developer> getByName(String name);
    List<Developer> getByFoundationYear(int foundationYear);
    Developer save(Developer developer);
    void delete(Integer developerId);
}
