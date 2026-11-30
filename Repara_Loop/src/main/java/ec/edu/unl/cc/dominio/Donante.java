package ec.edu.unl.cc.dominio;

import java.util.ArrayList;
import java.util.List;

/**
 * Persona  que entrega equipos dañados
 * Hereda de Persona
 */
public class Donante extends Persona {

    private static int contadorDonantes = 0;

    private String direccion;
    private final List<EquipoDonante> equiposDonados;

    public Donante(String id, String nombreCompleto, String telefono, String correo, String direccion) {
        super(id, nombreCompleto, telefono, correo);
        setDireccion(direccion);
        this.equiposDonados = new ArrayList<>();
        contadorDonantes++;
    }

    /** Agrega a la lista un equipo entregado por este donante. */
    public void agregarEquipo(EquipoDonante equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo es obligatorio.");
        }
        if (equipo.getDonante() != this) {
            throw new IllegalArgumentException("El equipo " + equipo.getCodigo() + " pertenece a otro donante.");
        }
        if (equiposDonados.contains(equipo)) {
            throw new IllegalArgumentException("El equipo " + equipo.getCodigo() + " ya está registrado.");
        }
        equiposDonados.add(equipo);
    }

    // Polimorfismo

    @Override
    public String obtenerRol() {
        return "Donante";
    }

    @Override
    public String mostrarDatos() {
        return datosBasicos() + " | Dirección: " + direccion
                + " | Equipos donados: " + equiposDonados.size();
    }

    // Getters

    public static int getContadorDonantes() {
        return contadorDonantes;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<EquipoDonante> getEquiposDonados() {
        return new ArrayList<>(equiposDonados);
    }

    //  Setters con validación

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección es obligatoria.");
        }
        this.direccion = direccion.trim();
    }
}
