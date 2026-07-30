package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Desarrolladora;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Genero;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface GeneroCrudRepository extends CrudRepository<Genero, Integer> {
    Optional<Genero> findByNombreGenero(String nombreGenero);
}
