package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetail;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface DetalleCompraMapper {

    @Mappings({
            @Mapping(source = "detalleCompraId", target = "purchaseDetailId"),
            @Mapping(source = "compra.compraId", target = "purchaseId"),
            @Mapping(source = "cliente.cliente_id", target = "clientId"),
            @Mapping(source = "videojuego.videojuegoId", target = "videogameId"),
            @Mapping(source = "cantidad", target = "quantity"),
            @Mapping(source = "precioUnitario", target = "unitPrice")
    })
    PurchaseDetail toDomain(mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.DetalleCompra entity);

    @InheritInverseConfiguration
    @Mapping(target = "compra", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "videojuego", ignore = true)
    mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.DetalleCompra toEntity(PurchaseDetail purchaseDetail);
}
