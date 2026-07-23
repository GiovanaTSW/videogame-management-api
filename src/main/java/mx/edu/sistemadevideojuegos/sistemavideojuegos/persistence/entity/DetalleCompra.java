package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity;

import jakarta.persistence.*;

import java.util.List;

public class DetalleCompra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "detalle_compra", nullable = false)
    private Integer detalle_compra;

    @ManyToOne
    @JoinColumn(name = "compra_id", nullable = false)
    private Compra compra;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @OneToMany
    @JoinColumn(name = "videojuego_id", nullable = false)
    private List<Videojuego> videojuegos;

    private Integer cantidad;

    private double precio_unitario;

    public Integer getDetalle_compra() {
        return detalle_compra;
    }

    public void setDetalle_compra(Integer detalle_compra) {
        this.detalle_compra = detalle_compra;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Videojuego> getVideojuegos() {
        return videojuegos;
    }

    public void setVideojuegos(List<Videojuego> videojuegos) {
        this.videojuegos = videojuegos;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }
}
