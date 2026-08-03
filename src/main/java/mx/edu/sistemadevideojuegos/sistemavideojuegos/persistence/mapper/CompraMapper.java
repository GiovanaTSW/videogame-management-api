package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CompraMapper {
    @Mappings({
            @Mapping(source = "compraId", target = "purchaseId"),
            @Mapping(source = "fechaCompra", target = "date"),
            @Mapping(source = "total", target = "total"),
            @Mapping(source = "metodoPago", target = "paymentMethod"),
            @Mapping(source = "cliente.cliente_id", target = "clientId"),
            @Mapping(target = "details", ignore = true)
    })
    Purchase toDomain(mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Compra entity);

    @InheritInverseConfiguration
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Compra toEntity(Purchase purchase);
}