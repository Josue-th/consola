package model;

/**
 * Clase abstracta que representa el modelo base para cualquier contenido audiovisual.
 * Aplica el principio de encapsulamiento.
 */
public abstract class ContenidoAudiovisual {
    private String id;
    private String titulo;
    private int anoPublicacion;
    private String genero;

    // Constructor completo
    public ContenidoAudiovisual(String id, String titulo, int anoPublicacion, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.anoPublicacion = anoPublicacion;
        this.genero = genero;
    }

    // Métodos Getters y Setters (Nombres claros y descriptivos)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoPublicacion() {
        return anoPublicacion;
    }

    public void setAnoPublicacion(int anoPublicacion) {
        this.anoPublicacion = anoPublicacion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    /**
     * Método abstracto para que cada subclase muestre sus detalles específicos.
     * Esto facilita el Principio de Abstracción y Polimorfismo.
     */
    public abstract String obtenerDetalles();
}