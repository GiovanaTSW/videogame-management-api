package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Desarrolladora;
import org.springframework.data.repository.CrudRepository;

public interface GeneroCrudRepository extends CrudRepository<Desarrolladora, Integer> {
}
