package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Genre;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface GeneroMapper {

    @Mappings({
            @Mapping(source = "generoId", target = "genreId"),
            @Mapping(source = "nombreGenero", target = "genreName")
    })
    Genre toDomain(mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Genero entity);

    @InheritInverseConfiguration
    mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Genero toEntity(Genre genre);
}
