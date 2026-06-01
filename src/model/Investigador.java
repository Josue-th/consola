package model;

/**
 * Clase que representa a un Investigador encargado de los documentales.
 */
public class Investigador {
    private String idInvestigador;
    private String nombreCompleto;
    private String especialidad;

    public Investigador(String idInvestigador, String nombreCompleto, String especialidad) {
        this.idInvestigador = idInvestigador;
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
    }

    // Getters y Setters
    public String getIdInvestigador() {
        return idInvestigador;
    }

    public void setIdInvestigador(String idInvestigador) {
        this.idInvestigador = idInvestigador;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return String.format("%s (Especialidad: %s)", nombreCompleto, especialidad);
    }
}