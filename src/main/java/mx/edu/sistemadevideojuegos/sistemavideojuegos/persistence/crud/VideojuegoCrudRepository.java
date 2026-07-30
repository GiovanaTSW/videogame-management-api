package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Videojuego;
import org.springframework.data.repository.CrudRepository;

public interface VideojuegoCrudRepository extends CrudRepository<Videojuego, Integer> {
}
