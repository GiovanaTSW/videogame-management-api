package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Desarrolladora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "desarrolladora_id", nullable = false)
    private Integer id;

    @Column(name = "nombre_desarrolladora", nullable = false)
    private String nombre_desarrolladora;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre_desarrolladora() {
        return nombre_desarrolladora;
    }

    public void setNombre_desarrolladora(String nombre_desarrolladora) {
        this.nombre_desarrolladora = nombre_desarrolladora;
    }
}
