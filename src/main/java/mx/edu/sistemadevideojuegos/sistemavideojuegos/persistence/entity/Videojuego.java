package mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity;

import jakarta.persistence.*;

public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "videojuego", nullable = false)
    private Integer videojuego_id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "anio_lanzamiento", nullable = false)
    private Integer anio_lanzamiento;

    @ManyToOne
    @JoinColumn(name = "desarrolladora_id", nullable = false)
    private Desarrolladora desarrolladora;

    @ManyToOne
    @JoinColumn(name = "genero_id", nullable = false)
    private Genero genero;

    @ManyToOne
    @JoinColumn(name = "consola_id", nullable = false)
    private Consola consola;

    public Integer getVideojuego_id() {
        return videojuego_id;
    }

    public void setVideojuego_id(Integer videojuego_id) {
        this.videojuego_id = videojuego_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getAnio_lanzamiento() {
        return anio_lanzamiento;
    }

    public void setAnio_lanzamiento(Integer anio_lanzamiento) {
        this.anio_lanzamiento = anio_lanzamiento;
    }

    public Desarrolladora getDesarrolladora() {
        return desarrolladora;
    }

    public void setDesarrolladora(Desarrolladora desarrolladora) {
        this.desarrolladora = desarrolladora;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public Consola getConsola() {
        return consola;
    }

    public void setConsola(Consola consola) {
        this.consola = consola;
    }
}
