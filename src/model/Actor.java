package model;

/**
 * Clase que representa a un Actor de contenido audiovisual.
 */
public class Actor {
    private String idActor;
    private String nombre;
    private String papelPrincipal;

    public Actor(String idActor, String nombre, String papelPrincipal) {
        this.idActor = idActor;
        this.nombre = nombre;
        this.papelPrincipal = papelPrincipal;
    }

    // Getters y Setters
    public String getIdActor() {
        return idActor;
    }

    public void setIdActor(String idActor) {
        this.idActor = idActor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPapelPrincipal() {
        return papelPrincipal;
    }

    public void setPapelPrincipal(String papelPrincipal) {
        this.papelPrincipal = papelPrincipal;
    }

    @Override
    public String toString() {
        return String.format("%s como '%s'", nombre, papelPrincipal);
    }
}