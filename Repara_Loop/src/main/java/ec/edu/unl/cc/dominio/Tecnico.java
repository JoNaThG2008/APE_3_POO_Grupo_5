package ec.edu.unl.cc.dominio;

/**
 * Persona que repara los equipos receptores.
 * Hereda de Persona.
 */
public class Tecnico extends Persona {

    private static int contadorTecnicos = 0;

    private String especialidad;
    private boolean disponible;
    private int reparacionesRealizadas;

    public Tecnico(String id, String nombreCompleto, String telefono, String correo, String especialidad) {
        super(id, nombreCompleto, telefono, correo);
        setEspecialidad(especialidad);
        this.disponible = true;
        this.reparacionesRealizadas = 0;
        contadorTecnicos++;
    }

    // El tecnico empieza una reparacion y deja de estar disponible.
    public void asignarReparacion() {
        if (!disponible) {
            throw new IllegalStateException("El técnico " + getNombreCompleto() + " ya tiene una reparación en curso.");
        }
        disponible = false;
    }

    // El tecnico termina su reparacion y vuelve a estar disponible
    public void terminarReparacion() {
        if (disponible) {
            throw new IllegalStateException("El técnico " + getNombreCompleto() + " no tiene una reparación en curso.");
        }
        disponible = true;
        reparacionesRealizadas++;
    }

    //  Polimorfismo

    @Override
    public String obtenerRol() {
        return "Técnico";
    }

    @Override
    public String mostrarDatos() {
        String estado;
        if (disponible) {
            estado = "disponible";
        } else {
            estado = "ocupado";
        }
        return datosBasicos() + " | Especialidad: " + especialidad
                + " | Estado: " + estado + " | Reparaciones: " + reparacionesRealizadas;
    }

    // Getters

    public static int getContadorTecnicos() {
        return contadorTecnicos;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public int getReparacionesRealizadas() {
        return reparacionesRealizadas;
    }

    //  Setters con validacion

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad es obligatoria.");
        }
        this.especialidad = especialidad.trim();
    }
}
