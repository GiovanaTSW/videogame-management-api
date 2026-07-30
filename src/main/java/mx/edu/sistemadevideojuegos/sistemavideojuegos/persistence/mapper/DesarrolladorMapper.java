package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Developer;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface DesarrolladorMapper {

    @Mappings({
            @Mapping(source = "id", target = "developerId"),
            @Mapping(source = "nombre", target = "name"),
            @Mapping(source = "anioFundacion", target = "foundationYear")
    })
    Developer toDomain(mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Desarrolladora entity);

    @InheritInverseConfiguration
    mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Desarrolladora toEntity(Developer developer);
}
