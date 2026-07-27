package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain;

import java.time.LocalDate;

public class Purchase {
    private Integer purchaseId;
    private LocalDate date;
    private Double total;
    private String paymentMethod;
    private Integer clientId;

    public Purchase() {
    }

    public Integer getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(Integer purchaseId) {
        this.purchaseId = purchaseId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public boolean isEmpty() {
        return this.purchaseId == null;
    }
}
