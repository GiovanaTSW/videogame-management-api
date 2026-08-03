package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain;

public class PurchaseDetailItem {

    private Integer videogameId;
    private Integer quantity;
    private Double unitPrice;

    public PurchaseDetailItem() {}

    public Integer getVideogameId() {
        return videogameId;
    }

    public void setVideogameId(Integer videogameId) {
        this.videogameId = videogameId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }
}