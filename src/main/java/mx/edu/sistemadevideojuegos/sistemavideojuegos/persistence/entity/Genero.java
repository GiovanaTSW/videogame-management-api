package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "genero")
public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "genero_id", nullable = false)
    private Integer generoId;

    @Column(name = "nombre_genero", nullable = false)
    private Integer nombreGenero;

    public Integer getGeneroId() {
        return generoId;
    }

    public void setGeneroId(Integer generoId) {
        this.generoId = generoId;
    }

    public Integer getNombreGenero() {
        return nombreGenero;
    }

    public void setNombreGenero(Integer nombreGenero) {
        this.nombreGenero = nombreGenero;
    }
}
