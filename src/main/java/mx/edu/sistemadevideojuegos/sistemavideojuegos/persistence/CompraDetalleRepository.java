package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetail;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseDetailRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.ClienteCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.CompraCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.DetalleCompraCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.VideojuegoCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Compra;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.DetalleCompra;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Videojuego;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.DetalleCompraMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CompraDetalleRepository implements PurchaseDetailRepository {

    private final DetalleCompraCrudRepository crudRepository;
    private final CompraCrudRepository compraCrudRepository;
    private final ClienteCrudRepository clienteCrudRepository;
    private final VideojuegoCrudRepository videojuegoCrudRepository;
    private final DetalleCompraMapper mapper;

    public CompraDetalleRepository(DetalleCompraCrudRepository crudRepository,
                                   CompraCrudRepository compraCrudRepository,
                                   ClienteCrudRepository clienteCrudRepository,
                                   VideojuegoCrudRepository videojuegoCrudRepository,
                                   DetalleCompraMapper mapper) {
        this.crudRepository = crudRepository;
        this.compraCrudRepository = compraCrudRepository;
        this.clienteCrudRepository = clienteCrudRepository;
        this.videojuegoCrudRepository = videojuegoCrudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<PurchaseDetail> getAll() {
        List<PurchaseDetail> result = new ArrayList<>();
        crudRepository.findAll().forEach(e -> result.add(mapper.toDomain(e)));
        return result;
    }

    @Override
    public Optional<PurchaseDetail> getById(int purchaseDetailId) {
        return crudRepository.findById(purchaseDetailId).map(mapper::toDomain);
    }

    @Override
    public List<PurchaseDetail> getByPurchase(int purchaseId) {
        List<PurchaseDetail> result = new ArrayList<>();
        for (DetalleCompra entity : crudRepository.findAll()) {
            if (entity.getCompra() != null && entity.getCompra().getCompraId().equals(purchaseId)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public List<PurchaseDetail> getByVideogame(int videogameId) {
        List<PurchaseDetail> result = new ArrayList<>();
        for (DetalleCompra entity : crudRepository.findAll()) {
            if (entity.getVideojuego() != null && entity.getVideojuego().getVideojuegoId().equals(videogameId)) {
                result.add(mapper.toDomain(entity));
            }
        }
        return result;
    }

    @Override
    public PurchaseDetail save(PurchaseDetail purchaseDetail) {
        DetalleCompra entity = mapper.toEntity(purchaseDetail);

        Compra compra = compraCrudRepository.findById(purchaseDetail.getPurchaseId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe una compra con id " + purchaseDetail.getPurchaseId()));

        Cliente cliente = clienteCrudRepository.findById(purchaseDetail.getClientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe un cliente con id " + purchaseDetail.getClientId()));

        Videojuego videojuego = videojuegoCrudRepository.findById(purchaseDetail.getVideogameId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe un videojuego con id " + purchaseDetail.getVideogameId()));

        entity.setCompra(compra);
        entity.setCliente(cliente);
        entity.setVideojuego(videojuego);

        return mapper.toDomain(crudRepository.save(entity));
    }

    @Override
    public void delete(Integer purchaseDetailId) {
        crudRepository.deleteById(purchaseDetailId);
    }
}