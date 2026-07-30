package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Videojuego;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface VideojuegoCrudRepository extends CrudRepository<Videojuego, Integer> {
    Optional<Videojuego> findByNombre(String nombre);

    @Query("SELECT v FROM Videojuego v WHERE v.desarrolladora.id = :developerId")
    List<Videojuego> findByDeveloperId(@Param("developerId") Integer developerId);

    @Query("SELECT v FROM Videojuego v WHERE v.genero.generoId = :genreId")
    List<Videojuego> findByGenreId(@Param("genreId") Integer genreId);

    @Query("SELECT v FROM Videojuego v WHERE v.consola.consolaId = :consoleId")
    List<Videojuego> findByConsoleId(@Param("consoleId") Integer consoleId);
}
