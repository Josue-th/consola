package model;

public class Documental extends ContenidoAudiovisual {
    private String temaPrincipal;
    private Investigador investigador;

    public Documental(String id, String titulo, int anoPublicacion, String genero, String temaPrincipal, Investigador investigador) {
        super(id, titulo, anoPublicacion, genero);
        this.temaPrincipal = temaPrincipal;
        this.investigador = investigador;
    }

    public String getTemaPrincipal() {
        return temaPrincipal;
    }

    public Investigador getInvestigador() {
        return investigador;
    }

    @Override
    public String obtenerDetalles() {
        String infoInvestigador = (investigador != null) ? investigador.toString() : "No asignado";
        return String.format("DOCUMENTAL -> ID: %s | Título: %s | Año: %d | Tema: %s | Investigador: %s",
                getId(), getTitulo(), getAnoPublicacion(), temaPrincipal, infoInvestigador);
    }
}