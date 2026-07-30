package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Developer;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.DeveloperRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperService(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    public List<Developer> getAll() {
        return developerRepository.getAll();
    }

    public Optional<Developer> getById(int developerId) {
        return developerRepository.getById(developerId);
    }

    public Optional<Developer> getByName(String name) {
        return developerRepository.getByName(name);
    }

    public List<Developer> getByFoundationYear(int foundationYear) {
        return developerRepository.getByFoundationYear(foundationYear);
    }

    public Developer save(Developer developer) {
        return developerRepository.save(developer);
    }

    public void delete(Integer developerId) {
        developerRepository.delete(developerId);
    }
}
