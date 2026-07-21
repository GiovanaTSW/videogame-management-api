package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Compra;
import org.springframework.data.repository.CrudRepository;

public interface CompraCrudRepository extends CrudRepository<Compra, Integer> {
}
