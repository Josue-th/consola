package model;

public class Pelicula extends ContenidoAudiovisual {
    private String director;
    private int duracionMinutos;

    public Pelicula(String id, String titulo, int anoPublicacion, String genero, String director, int duracionMinutos) {
        super(id, titulo, anoPublicacion, genero); // Llama al constructor de la clase padre
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    public String getDirector() {
        return director;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    @Override
    public String obtenerDetalles() {
        return String.format("PELÍCULA -> ID: %s | Título: %s | Año: %d | Género: %s | Director: %s | Duración: %d min",
                getId(), getTitulo(), getAnoPublicacion(), getGenero(), director, duracionMinutos);
    }
}