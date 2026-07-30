package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "consola")
public class Consola {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "consola_id", nullable = false)
    private Integer consolaId;

    private String modelo;

    public Integer getConsolaId() {
        return consolaId;
    }

    public void setConsolaId(Integer consolaId) {
        this.consolaId = consolaId;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
