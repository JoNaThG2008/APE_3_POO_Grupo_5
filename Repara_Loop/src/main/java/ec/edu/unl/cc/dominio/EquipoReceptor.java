package ec.edu.unl.cc.dominio;

/**
 * Equipo que necesita un componente para volver a funcionar.
 * Hereda de Equipo.
 */
public class EquipoReceptor extends Equipo {

    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_EN_REPARACION = "En reparación";
    public static final String ESTADO_REPARADO = "Reparado";

    private static int contadorEquiposReceptores = 0;

    private String tipoComponenteRequerido;
    private int capacidadMinimaRequerida;
    private String estado;

    public EquipoReceptor(String codigo, String marca, String modelo,
                          String tipoComponenteRequerido, int capacidadMinimaRequerida) {
        super(codigo, marca, modelo);
        setTipoComponenteRequerido(tipoComponenteRequerido);
        setCapacidadMinimaRequerida(capacidadMinimaRequerida);
        this.estado = ESTADO_PENDIENTE;
        contadorEquiposReceptores++;
    }

    // El equipo entra a reparacion.
    public void iniciarReparacion() {
        if (!estado.equals(ESTADO_PENDIENTE)) {
            throw new IllegalStateException("El equipo " + getCodigo() + " no está pendiente (estado: " + estado + ").");
        }
        estado = ESTADO_EN_REPARACION;
    }

    // Termina la reparacion: queda reparado si salió bien o vuelve a pendiente si fallo.
    public void finalizarReparacion(boolean exitosa) {
        if (!estado.equals(ESTADO_EN_REPARACION)) {
            throw new IllegalStateException("El equipo " + getCodigo() + " no está en reparación.");
        }
        if (exitosa) {
            estado = ESTADO_REPARADO;
        } else {
            estado = ESTADO_PENDIENTE;
        }
    }

    // Polimorfismo

    @Override
    public String obtenerTipoEquipo() {
        return "Equipo receptor";
    }

    @Override
    public String describirEstado() {
        return datosBasicos() + " | Requiere: " + tipoComponenteRequerido
                + " de " + capacidadMinimaRequerida + " o más | Estado: " + estado;
    }

    //  Getters

    public static int getContadorEquiposReceptores() {
        return contadorEquiposReceptores;
    }

    public String getTipoComponenteRequerido() {
        return tipoComponenteRequerido;
    }

    public int getCapacidadMinimaRequerida() {
        return capacidadMinimaRequerida;
    }

    public String getEstado() {
        return estado;
    }

    // Setters con validacion

    public void setTipoComponenteRequerido(String tipoComponenteRequerido) {
        this.tipoComponenteRequerido = validarTexto(tipoComponenteRequerido, "tipo de componente requerido");
    }

    public void setCapacidadMinimaRequerida(int capacidadMinimaRequerida) {
        if (capacidadMinimaRequerida < ComponenteRecuperado.CAPACIDAD_MINIMA) {
            throw new IllegalArgumentException("La capacidad mínima requerida debe ser mayor o igual a "
                    + ComponenteRecuperado.CAPACIDAD_MINIMA + ".");
        }
        this.capacidadMinimaRequerida = capacidadMinimaRequerida;
    }
}
