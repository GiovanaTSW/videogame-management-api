package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetail;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseDetailRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseDetailService {
    private final PurchaseDetailRepository purchaseDetailRepository;

    public PurchaseDetailService(PurchaseDetailRepository purchaseDetailRepository) {
        this.purchaseDetailRepository = purchaseDetailRepository;
    }

    public List<PurchaseDetail> getAll() {
        return purchaseDetailRepository.getAll();
    }

    public Optional<PurchaseDetail> getById(int purchaseDetailId) {
        return purchaseDetailRepository.getById(purchaseDetailId);
    }

    public List<PurchaseDetail> getByPurchase(int purchaseId) {
        return purchaseDetailRepository.getByPurchase(purchaseId);
    }

    public List<PurchaseDetail> getByVideogame(int videogameId) {
        return purchaseDetailRepository.getByVideogame(videogameId);
    }

    public PurchaseDetail save(PurchaseDetail purchaseDetail) {
        return purchaseDetailRepository.save(purchaseDetail);
    }

    public void delete(Integer purchaseDetailId) {
        purchaseDetailRepository.delete(purchaseDetailId);
    }
}
