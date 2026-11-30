package ec.edu.unl.cc.dominio;

import java.util.ArrayList;
import java.util.List;

/**
 * Equipo dañado que entrega un donante y del que se recuperan componentes.
 * Hereda de Equipo.
 */
public class EquipoDonante extends Equipo {

    private static int contadorEquiposDonantes = 0;

    private String diagnostico;
    private final Donante donante;
    private final List<ComponenteRecuperado> componentes;

    public EquipoDonante(String codigo, String marca, String modelo, String diagnostico, Donante donante) {
        super(codigo, marca, modelo);
        setDiagnostico(diagnostico);
        if (donante == null) {
            throw new IllegalArgumentException("El donante es obligatorio.");
        }
        this.donante = donante;
        this.componentes = new ArrayList<>();
        contadorEquiposDonantes++;
    }

    // Agrega a la lista un componente que fue recuperado de este equipo.
    public void agregarComponente(ComponenteRecuperado componente) {
        if (componente == null) {
            throw new IllegalArgumentException("El componente es obligatorio.");
        }
        if (componente.getEquipoDonante() != this) {
            throw new IllegalArgumentException("El componente " + componente.getCodigo() + " proviene de otro equipo.");
        }
        if (componentes.contains(componente)) {
            throw new IllegalArgumentException("El componente " + componente.getCodigo() + " ya está registrado.");
        }
        componentes.add(componente);
    }

    // Polimorfismo

    @Override
    public String obtenerTipoEquipo() {
        return "Equipo donante";
    }

    @Override
    public String describirEstado() {
        return datosBasicos() + " | Diagnóstico: " + diagnostico
                + " | Donado por: " + donante.getNombreCompleto()
                + " | Componentes recuperados: " + componentes.size();
    }

    //  Getters

    public static int getContadorEquiposDonantes() {
        return contadorEquiposDonantes;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public Donante getDonante() {
        return donante;
    }

    public List<ComponenteRecuperado> getComponentes() {
        return new ArrayList<>(componentes);
    }

    // Setters con validación

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = validarTexto(diagnostico, "diagnóstico");
    }
}
