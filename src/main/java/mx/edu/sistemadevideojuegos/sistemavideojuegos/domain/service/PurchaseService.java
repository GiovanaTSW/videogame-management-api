package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetail;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseDetailRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final PurchaseDetailRepository purchaseDetailRepository;

    public PurchaseService(PurchaseRepository purchaseRepository,
                           PurchaseDetailRepository purchaseDetailRepository) {
        this.purchaseRepository = purchaseRepository;
        this.purchaseDetailRepository = purchaseDetailRepository;
    }

    public List<Purchase> getAll() {
        return purchaseRepository.getAll();
    }

    public Optional<Purchase> getById(int purchaseId) {
        return purchaseRepository.getById(purchaseId);
    }

    public Optional<List<Purchase>> getByClientId(int clientId) {
        return purchaseRepository.getByClient(clientId);
    }

    public List<Purchase> getByPaymentMethod(String paymentMethod) {
        return purchaseRepository.getByPaymentMethod(paymentMethod);
    }

    public Purchase save(Purchase purchase) {
        return purchaseRepository.save(purchase);
    }

    public void delete(Integer purchaseId) {
        // Borra primero los detalles de compra asociados (evita el error de FK)
        List<PurchaseDetail> details = purchaseDetailRepository.getByPurchase(purchaseId);
        for (PurchaseDetail detail : details) {
            purchaseDetailRepository.delete(detail.getPurchaseDetailId());
        }
        purchaseRepository.delete(purchaseId);
    }
}