package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain;

public class Videogame {

    private Integer videogameId;
    private String videogameName;
    private Integer releaseYear;
    private Integer developerId;
    private Integer genreId;
    private Integer consoleId;

    public Videogame(){}

    public Integer getVideogameId() {
        return videogameId;
    }

    public void setVideogameId(Integer videogameId) {
        this.videogameId = videogameId;
    }

    public String getName() {
        return videogameName;
    }

    public void setName(String name) {
        this.videogameName = name;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Integer getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(Integer developerId) {
        this.developerId = developerId;
    }

    public Integer getGenreId() {
        return genreId;
    }

    public void setGenreId(Integer genreId) {
        this.genreId = genreId;
    }

    public Integer getConsoleId() {
        return consoleId;
    }

    public void setConsoleId(Integer consoleId) {
        this.consoleId = consoleId;
    }
}
