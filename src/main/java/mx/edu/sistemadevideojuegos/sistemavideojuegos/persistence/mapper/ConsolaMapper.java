package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Console;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ConsolaMapper {

    @Mappings({
            @Mapping(source = "consolaId", target = "consoleId"),
            @Mapping(source = "modelo", target = "model")
    })
    Console toDomain(mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Consola entity);

    @InheritInverseConfiguration
    mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Consola toEntity(Console console);
}
