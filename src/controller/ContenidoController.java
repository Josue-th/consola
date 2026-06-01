package controller;

import model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador que gestiona la lógica de negocio y la persistencia de datos (CSV).
 * Cumple con el Principio de Responsabilidad Única (SRP) y manejo robusto de excepciones.
 */
public class ContenidoController {
    private List<ContenidoAudiovisual> listaContenidos;
    private final String rutaArchivo = "contenidos.csv";

    public ContenidoController() {
        this.listaContenidos = new ArrayList<>();
    }

    public void agregarContenido(ContenidoAudiovisual contenido) {
        listaContenidos.add(contenido);
    }

    public List<ContenidoAudiovisual> getListaContenidos() {
        return listaContenidos;
    }

    /**
     * ETAPA 1: Escritura de Archivos CSV
     * Guarda todo el estado del sistema manteniendo las relaciones jerárquicas.
     */
    public void guardarEnArchivo() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (ContenidoAudiovisual contenido : listaContenidos) {
                
                if (contenido instanceof Pelicula) {
                    Pelicula p = (Pelicula) contenido;
                    // Formato: PELICULA,id,titulo,ano,genero,director,duracion
                    writer.write(String.format("PELICULA,%s,%s,%d,%s,%s,%d\n",
                            p.getId(), p.getTitulo(), p.getAnoPublicacion(), p.getGenero(), 
                            p.getDirector(), p.getDuracionMinutos()));
                    
                } else if (contenido instanceof Documental) {
                    Documental d = (Documental) contenido;
                    Investigador inv = d.getInvestigador();
                    // Guardamos primero los datos del investigador si existe
                    String idInv = (inv != null) ? inv.getIdInvestigador() : "NULL";
                    String nomInv = (inv != null) ? inv.getNombreCompleto() : "NULL";
                    String espInv = (inv != null) ? inv.getEspecialidad() : "NULL";
                    
                    // Formato: DOCUMENTAL,id,titulo,ano,genero,tema,idInv,nombreInv,especialidadInv
                    writer.write(String.format("DOCUMENTAL,%s,%s,%d,%s,%s,%s,%s,%s\n",
                            d.getId(), d.getTitulo(), d.getAnoPublicacion(), d.getGenero(), 
                            d.getTemaPrincipal(), idInv, nomInv, espInv));
                    
                } else if (contenido instanceof SerieDeTV) {
                    SerieDeTV s = (SerieDeTV) contenido;
                    // Formato: SERIE,id,titulo,ano,genero
                    writer.write(String.format("SERIE,%s,%s,%d,%s\n",
                            s.getId(), s.getTitulo(), s.getAnoPublicacion(), s.getGenero()));
                    
                    // Guardamos sus temporadas asociadas inmediatamente abajo
                    for (Temporada t : s.getTemporadas()) {
                        // Formato: TEMPORADA,idSerie,numeroTemporada,cantidadEpisodios
                        writer.write(String.format("TEMPORADA,%s,%d,%d\n",
                                s.getId(), t.getNumeroTemporada(), t.getCantidadEpisodios()));
                    }
                    
                    // Guardamos sus actores asociados inmediatamente abajo
                    for (Actor a : s.getElenco()) {
                        // Formato: ACTOR,idSerie,idActor,nombre,papelPrincipal
                        writer.write(String.format("ACTOR,%s,%s,%s,%s\n",
                                s.getId(), a.getIdActor(), a.getNombre(), a.getPapelPrincipal()));
                    }
                }
            }
        }
    }

    /**
     * ETAPA 1: Lectura de Archivos CSV
     * Reconstruye los objetos y reasigna los componentes mediante composición.
     */
    public void cargarDesdeArchivo() throws IOException {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) return;

        listaContenidos.clear();
        // Variable de apoyo para recordar a qué serie le pertenecen las temporadas/actores siguientes
        SerieDeTV ultimaSerieCargada = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length < 2) continue; // Evita líneas vacías o corruptas

                String tipo = datos[0];

                switch (tipo) {
                    case "PELICULA":
                        listaContenidos.add(new Pelicula(
                                datos[1], datos[2], Integer.parseInt(datos[3]), datos[4], 
                                datos[5], Integer.parseInt(datos[6])
                        ));
                        break;

                    case "DOCUMENTAL":
                        Investigador inv = null;
                        if (!datos[6].equals("NULL")) {
                            inv = new Investigador(datos[6], datos[7], datos[8]);
                        }
                        listaContenidos.add(new Documental(
                                datos[1], datos[2], Integer.parseInt(datos[3]), datos[4], 
                                datos[5], inv
                        ));
                        break;

                    case "SERIE":
                        ultimaSerieCargada = new SerieDeTV(
                                datos[1], datos[2], Integer.parseInt(datos[3]), datos[4]
                        );
                        listaContenidos.add(ultimaSerieCargada);
                        break;

                    case "TEMPORADA":
                        // Si hay una serie cargada y coincide con el ID guardado
                        if (ultimaSerieCargada != null && ultimaSerieCargada.getId().equals(datos[1])) {
                            int numTemp = Integer.parseInt(datos[2]);
                            int cantEps = Integer.parseInt(datos[3]);
                            ultimaSerieCargada.agregarTemporada(new Temporada(numTemp, cantEps));
                        }
                        break;

                    case "ACTOR":
                        if (ultimaSerieCargada != null && ultimaSerieCargada.getId().equals(datos[1])) {
                            ultimaSerieCargada.agregarActor(new Actor(datos[2], datos[3], datos[4]));
                        }
                        break;
                }
            }
        }
    }
}