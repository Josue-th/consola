package model;

import java.util.ArrayList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private List<Temporada> temporadas;
    private List<Actor> elenco;

    public SerieDeTV(String id, String titulo, int anoPublicacion, String genero) {
        super(id, titulo, anoPublicacion, genero);
        this.temporadas = new ArrayList<>();
        this.elenco = new ArrayList<>();
    }

    public void agregarTemporada(Temporada temporada) {
        this.temporadas.add(temporada);
    }

    public void agregarActor(Actor actor) {
        this.elenco.add(actor);
    }

    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    public List<Actor> getElenco() {
        return elenco;
    }

    @Override
    public String obtenerDetalles() {
        return String.format("SERIE TV -> ID: %s | Título: %s | Año: %d | Género: %s | Temporadas Totales: %d | Actores: %d",
                getId(), getTitulo(), getAnoPublicacion(), getGenero(), temporadas.size(), elenco.size());
    }
}