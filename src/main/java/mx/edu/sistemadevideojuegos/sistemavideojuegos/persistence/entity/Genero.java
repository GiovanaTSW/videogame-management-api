package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "genero", nullable = false)
    private Integer genero_id;

    @Column(name = "modelo", nullable = false)
    private String modelo;

    public Integer getGenero_id() {
        return genero_id;
    }

    public void setGenero_id(Integer genero_id) {
        this.genero_id = genero_id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
