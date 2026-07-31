package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.ClienteCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.CompraCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Compra;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.mapper.CompraMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CompraRepository implements PurchaseRepository {

    private final CompraCrudRepository crudRepository;
    private final ClienteCrudRepository clienteCrudRepository;
    private final CompraMapper mapper;

    public CompraRepository(CompraCrudRepository crudRepository,
                            ClienteCrudRepository clienteCrudRepository,
                            CompraMapper mapper) {
        this.crudRepository = crudRepository;
        this.clienteCrudRepository = clienteCrudRepository;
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
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + purchase.getClientId()));
        entity.setCliente(cliente);

        return mapper.toDomain(crudRepository.save(entity));
    }

    @Override
    public void delete(Integer purchaseId) {
        crudRepository.deleteById(purchaseId);
    }
}
