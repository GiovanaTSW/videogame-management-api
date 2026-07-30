package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Videogame;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface VideojuegoMapper {

    @Mappings({
            @Mapping(source = "videojuegoId", target = "videogameId"),
            @Mapping(source = "nombre", target = "name"),
            @Mapping(source = "anioLanzamiento", target = "releaseYear"),
            @Mapping(source = "desarrolladora.id", target = "developerId"),
            @Mapping(source = "genero.generoId", target = "genreId"),
            @Mapping(source = "consola.consolaId", target = "consoleId")
    })
    Videogame toDomain(mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Videojuego entity);

    @InheritInverseConfiguration
    @Mapping(target = "desarrolladora", ignore = true)
    @Mapping(target = "genero", ignore = true)
    @Mapping(target = "consola", ignore = true)

    mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Videojuego toEntity(Videogame videogame);
}
