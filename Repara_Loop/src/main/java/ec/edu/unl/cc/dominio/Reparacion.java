package ec.edu.unl.cc.dominio;

import java.time.LocalDate;

/**
 * Registro de la instalación de un componente recuperado en un equipo receptor, hecha por un técnico.
 */
public class Reparacion {

    public static final String ESTADO_EN_CURSO = "En curso";
    public static final String ESTADO_EXITOSA = "Exitosa";
    public static final String ESTADO_FALLIDA = "Fallida";

    private static int contadorReparaciones = 0;

    private final String codigo;
    private final Tecnico tecnico;
    private final EquipoReceptor equipoReceptor;
    private final ComponenteRecuperado componente;
    private final LocalDate fecha;
    private String estado;
    private String observacion;

    public Reparacion(String codigo, Tecnico tecnico, EquipoReceptor equipoReceptor, ComponenteRecuperado componente) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de la reparación es obligatorio.");
        }
        if (tecnico == null) {
            throw new IllegalArgumentException("El técnico es obligatorio.");
        }
        if (equipoReceptor == null) {
            throw new IllegalArgumentException("El equipo receptor es obligatorio.");
        }
        if (componente == null) {
            throw new IllegalArgumentException("El componente es obligatorio.");
        }
        // Reglas del negocio: se revisan antes de cambiar el estado de cualquier objeto
        if (!tecnico.isDisponible()) {
            throw new IllegalStateException("El técnico " + tecnico.getNombreCompleto() + " no está disponible.");
        }
        if (!componente.isDisponible()) {
            throw new IllegalStateException("El componente " + componente.getCodigo() + " no está disponible.");
        }
        if (!componente.esCompatible(equipoReceptor)) {
            throw new IllegalArgumentException("El componente " + componente.getCodigo()
                    + " no es compatible con el equipo " + equipoReceptor.getCodigo() + ".");
        }
        if (!equipoReceptor.getEstado().equals(EquipoReceptor.ESTADO_PENDIENTE)) {
            throw new IllegalStateException("El equipo " + equipoReceptor.getCodigo() + " no está pendiente de reparación.");
        }

        this.codigo = codigo.trim();
        this.tecnico = tecnico;
        this.equipoReceptor = equipoReceptor;
        this.componente = componente;
        this.fecha = LocalDate.now();
        this.estado = ESTADO_EN_CURSO;
        this.observacion = "";

        tecnico.asignarReparacion();
        componente.marcarAsignado();
        equipoReceptor.iniciarReparacion();
        contadorReparaciones++;
    }

    /**
     * Cierra la reparación. Si falló, el componente vuelve a quedar disponible
     * y el equipo vuelve a estar pendiente.
     */
    public void finalizar(boolean exitosa, String observacion) {
        if (!estado.equals(ESTADO_EN_CURSO)) {
            throw new IllegalStateException("La reparación " + codigo + " ya fue finalizada.");
        }
        if (observacion == null || observacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La observación es obligatoria.");
        }
        this.observacion = observacion.trim();
        if (exitosa) {
            estado = ESTADO_EXITOSA;
        } else {
            estado = ESTADO_FALLIDA;
            componente.marcarDisponible();
        }
        equipoReceptor.finalizarReparacion(exitosa);
        tecnico.terminarReparacion();
    }

    //  Getters

    public static int getContadorReparaciones() {
        return contadorReparaciones;
    }

    public String getCodigo() {
        return codigo;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public EquipoReceptor getEquipoReceptor() {
        return equipoReceptor;
    }

    public ComponenteRecuperado getComponente() {
        return componente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public String getObservacion() {
        return observacion;
    }

    @Override
    public String toString() {
        String texto = codigo + " - " + fecha + " - Técnico: " + tecnico.getNombreCompleto()
                + " - Equipo: " + equipoReceptor.getCodigo() + " - Componente: " + componente.getCodigo()
                + " - Estado: " + estado;
        if (!observacion.isEmpty()) {
            texto = texto + " - Obs.: " + observacion;
        }
        return texto;
    }
}
