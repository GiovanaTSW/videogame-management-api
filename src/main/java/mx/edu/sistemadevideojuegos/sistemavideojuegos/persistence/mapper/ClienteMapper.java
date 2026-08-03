package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mappings({
            @Mapping(source = "cliente_id", target = "clientId"),
            @Mapping(source = "nombre", target = "name"),
            @Mapping(source = "apellido", target = "lastName"),
            @Mapping(source = "edad", target = "age"),
            @Mapping(source = "correo", target = "email"),
            @Mapping(source = "celular", target = "celphone"),
            @Mapping(source = "direccion", target = "direction"),
            @Mapping(source = "contrasena", target = "password"),
            @Mapping(source = "rol", target = "role")
    })
    Client toDomain(mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente entity);

    @InheritInverseConfiguration
    @Mapping(target = "compras", ignore = true)
    mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente toEntity(Client client);
}