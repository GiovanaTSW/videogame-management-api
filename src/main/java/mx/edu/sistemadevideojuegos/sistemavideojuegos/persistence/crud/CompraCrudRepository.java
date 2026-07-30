package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Compra;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CompraCrudRepository extends CrudRepository<Compra, Integer> {
    @Query("SELECT c FROM Compra c WHERE c.cliente.cliente_id = :clienteId")
    List<Compra> findByClienteId(@Param("clienteId") Integer clienteId);

    List<Compra> findByMetodoPago(String metodoPago);
}
