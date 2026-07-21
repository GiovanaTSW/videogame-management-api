package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity;

import jakarta.persistence.*;

@Entity
public class Consola {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "consola_id", nullable = false)
    private Integer consolaId;

    @Column(name = "nombre_marca", nullable = false)
    private String nombre_marca;

    public Integer getConsolaId() {
        return consolaId;
    }

    public void setConsolaId(Integer consolaId) {
        this.consolaId = consolaId;
    }

    public String getNombre_marca() {
        return nombre_marca;
    }

    public void setNombre_marca(String nombre_marca) {
        this.nombre_marca = nombre_marca;
    }
}
