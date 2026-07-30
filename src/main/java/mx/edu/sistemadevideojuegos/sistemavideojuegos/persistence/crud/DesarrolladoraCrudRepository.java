package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Desarrolladora;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface DesarrolladoraCrudRepository extends CrudRepository<Desarrolladora, Integer> {
    Optional<Desarrolladora> findByNombre(String nombre);
    List<Desarrolladora> findByAnioFundacion(Integer anioFundacion);
}
