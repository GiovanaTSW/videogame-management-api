package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetail;

import java.util.List;
import java.util.Optional;

public interface PurchaseDetailRepository {
    List<PurchaseDetail> getAll();
    Optional<PurchaseDetail> getById(int purchaseDetailId);
    List<PurchaseDetail> getByPurchase(int purchaseId);
    List<PurchaseDetail> getByVideogame(int videogameId);
    PurchaseDetail save(PurchaseDetail purchaseDetail);
    void delete(Integer purchaseDetailId);
}
