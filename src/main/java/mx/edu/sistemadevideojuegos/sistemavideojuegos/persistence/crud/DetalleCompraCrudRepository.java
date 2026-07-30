package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.DetalleCompra;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DetalleCompraCrudRepository extends CrudRepository<DetalleCompra, Integer> {
    @Query("SELECT d FROM DetalleCompra d WHERE d.compra.compraId = :purchaseId")
    List<DetalleCompra> findByPurchaseId(@Param("purchaseId") Integer purchaseId);

    @Query("SELECT d FROM DetalleCompra d WHERE d.videojuego.videojuegoId = :videogameId")
    List<DetalleCompra> findByVideogameId(@Param("videogameId") Integer videogameId);
}
