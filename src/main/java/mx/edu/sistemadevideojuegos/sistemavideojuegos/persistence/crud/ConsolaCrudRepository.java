package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Consola;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ConsolaCrudRepository extends CrudRepository<Consola, Integer> {
    Optional<Consola> findByModelo(String modelo);
}
