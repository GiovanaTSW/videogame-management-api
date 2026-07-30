package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Console;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.ConsoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsoleService {
    private final ConsoleRepository consoleRepository;

    public ConsoleService(ConsoleRepository consoleRepository) {
        this.consoleRepository = consoleRepository;
    }

    public List<Console> getAll() {
        return consoleRepository.getAll();
    }

    public Optional<Console> getById(Integer id) {
        return consoleRepository.getById(id);
    }

    public Optional<Console> getByModel(String model) {
        return consoleRepository.getByModel(model);
    }

    public Console save(Console console) {
        return consoleRepository.save(console);
    }

    public void delete(Integer consoleId) {
        consoleRepository.delete(consoleId);
    }
}
