package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetailItem;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.ClienteCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.CompraCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.VideojuegoCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Compra;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.DetalleCompra;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Videojuego;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.CompraMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CompraRepository implements PurchaseRepository {

    private final CompraCrudRepository crudRepository;
    private final ClienteCrudRepository clienteCrudRepository;
    private final VideojuegoCrudRepository videojuegoCrudRepository;
    private final CompraMapper mapper;

    public CompraRepository(CompraCrudRepository crudRepository,
                            ClienteCrudRepository clienteCrudRepository,
                            VideojuegoCrudRepository videojuegoCrudRepository,
                            CompraMapper mapper) {
        this.crudRepository = crudRepository;
        this.clienteCrudRepository = clienteCrudRepository;
        this.videojuegoCrudRepository = videojuegoCrudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Purchase> getAll() {
        List<Purchase> result = new ArrayList<>();
        crudRepository.findAll().forEach(e -> result.add(mapper.toDomain(e)));
        return result;
    }

    @Override
    public Optional<Purchase> getById(int purchaseId) {
        return crudRepository.findById(purchaseId).map(mapper::toDomain);
    }

    @Override
    public Optional<List<Purchase>> getByClient(int clientId) {
        List<Purchase> result = new ArrayList<>();
        for (Compra entity : crudRepository.findAll()) {
            if (entity.getCliente() != null && entity.getCliente().getCliente_id().equals(clientId)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result.isEmpty() ? Optional.empty() : Optional.of(result);
    }

    @Override
    public List<Purchase> getByPaymentMethod(String paymentMethod) {
        List<Purchase> result = new ArrayList<>();
        for (Compra entity : crudRepository.findAll()) {
            if (entity.getMetodoPago() != null && entity.getMetodoPago().equalsIgnoreCase(paymentMethod)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public Purchase save(Purchase purchase) {
        Compra entity = mapper.toEntity(purchase);

        Cliente cliente = clienteCrudRepository.findById(purchase.getClientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe un cliente con id " + purchase.getClientId()));
        entity.setCliente(cliente);

        // Construye los detalles (Maestro-Detalle) y los enlaza a la compra ANTES de guardar.
        // Gracias al cascade = ALL en Compra.detalles, un solo save() persiste todo junto.
        if (purchase.getDetails() != null && !purchase.getDetails().isEmpty()) {
            List<DetalleCompra> detalles = new ArrayList<>();

            for (PurchaseDetailItem item : purchase.getDetails()) {
                Videojuego videojuego = videojuegoCrudRepository.findById(item.getVideogameId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "No existe un videojuego con id " + item.getVideogameId()));

                DetalleCompra detalle = new DetalleCompra();
                detalle.setVideojuego(videojuego);
                detalle.setCliente(cliente);
                detalle.setCantidad(item.getQuantity());
                detalle.setPrecioUnitario(item.getUnitPrice());
                detalle.setCompra(entity); // referencia obligatoria hacia el "padre"

                detalles.add(detalle);
            }

            entity.setDetalles(detalles);
        }

        Compra saved = crudRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(Integer purchaseId) {
        crudRepository.deleteById(purchaseId);
    }
}