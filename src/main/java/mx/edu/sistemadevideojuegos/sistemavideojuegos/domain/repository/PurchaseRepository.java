package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;

import java.util.List;
import java.util.Optional;

public interface PurchaseRepository {
    List<Purchase> getAll();
    Optional<Purchase> getById(int purchaseId);
    Optional<List<Purchase>> getByClient(int clientId);
    List<Purchase> getByPaymentMethod(String paymentMethod);
    Purchase save(Purchase purchase);
    void delete(Integer purchaseId);
}