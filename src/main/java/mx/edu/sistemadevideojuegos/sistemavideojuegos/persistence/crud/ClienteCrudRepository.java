package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteCrudRepository extends CrudRepository<Cliente, Integer> {
    Optional<Cliente> findByCorreo(String correo);
    List<Cliente> findByNombre(String nombre);
    List<Cliente> findByApellido(String apellido);
}