package ec.edu.unl.cc.negocio;

import ec.edu.unl.cc.dominio.ComponenteRecuperado;
import ec.edu.unl.cc.dominio.Donante;
import ec.edu.unl.cc.dominio.Equipo;
import ec.edu.unl.cc.dominio.EquipoDonante;
import ec.edu.unl.cc.dominio.EquipoReceptor;
import ec.edu.unl.cc.dominio.Persona;
import ec.edu.unl.cc.dominio.Reparacion;
import ec.edu.unl.cc.dominio.Tecnico;

import java.util.ArrayList;
import java.util.List;

/**
 * Administra los registros de ReparaLoop.
 * RF01 Registrar donante                RF04 Registrar equipo receptor
 * RF02 Registrar equipo donante         RF05 Registrar técnico
 * RF03 Registrar componente recuperado  RF06 Registrar y finalizar reparación
 */
public class GestorReparaciones {

    private final List<Persona> personas;
    private final List<Equipo> equipos;
    private final List<ComponenteRecuperado> componentes;
    private final List<Reparacion> reparaciones;
    private final GestorCompatibilidad gestorCompatibilidad;

    public GestorReparaciones() {
        personas = new ArrayList<>();
        equipos = new ArrayList<>();
        componentes = new ArrayList<>();
        reparaciones = new ArrayList<>();
        gestorCompatibilidad = new GestorCompatibilidad();
    }

    //  RF01 y RF05: personas

    public Donante registrarDonante(String id, String nombreCompleto, String telefono,
                                    String correo, String direccion) {
        validarIdPersonaNuevo(id);
        Donante donante = new Donante(id, nombreCompleto, telefono, correo, direccion);
        personas.add(donante);
        return donante;
    }

    public Tecnico registrarTecnico(String id, String nombreCompleto, String telefono,
                                    String correo, String especialidad) {
        validarIdPersonaNuevo(id);
        Tecnico tecnico = new Tecnico(id, nombreCompleto, telefono, correo, especialidad);
        personas.add(tecnico);
        return tecnico;
    }

    //  RF02 y RF04: equipos

    public EquipoDonante registrarEquipoDonante(String codigo, String marca, String modelo,
                                                String diagnostico, String idDonante) {
        validarCodigoEquipoNuevo(codigo);
        Donante donante = obtenerDonante(idDonante);
        EquipoDonante equipo = new EquipoDonante(codigo, marca, modelo, diagnostico, donante);
        donante.agregarEquipo(equipo);
        equipos.add(equipo);
        return equipo;
    }

    public EquipoReceptor registrarEquipoReceptor(String codigo, String marca, String modelo,
                                                  String tipoComponenteRequerido, int capacidadMinimaRequerida) {
        validarCodigoEquipoNuevo(codigo);
        EquipoReceptor equipo = new EquipoReceptor(codigo, marca, modelo,
                tipoComponenteRequerido, capacidadMinimaRequerida);
        equipos.add(equipo);
        return equipo;
    }

    // RF03: componentes
    public ComponenteRecuperado registrarComponente(String codigo, String tipo, int capacidad, String interfaz,
                                                    boolean estadoPrueba, String codigoEquipoDonante) {
        if (buscarComponente(codigo) != null) {
            throw new IllegalArgumentException("Ya existe un componente con el código " + codigo.trim() + ".");
        }
        EquipoDonante equipo = obtenerEquipoDonante(codigoEquipoDonante);
        ComponenteRecuperado componente = new ComponenteRecuperado(codigo, tipo, capacidad,
                interfaz, estadoPrueba, equipo);
        equipo.agregarComponente(componente);
        componentes.add(componente);
        return componente;
    }

    public List<ComponenteRecuperado> buscarCompatibles(String codigoReceptor) {
        EquipoReceptor receptor = obtenerEquipoReceptor(codigoReceptor);
        return gestorCompatibilidad.buscarCompatibles(componentes, receptor);
    }

    // RF06: reparaciones

    public Reparacion registrarReparacion(String codigo, String idTecnico, String codigoReceptor,
                                          String codigoComponente) {
        if (buscarReparacion(codigo) != null) {
            throw new IllegalArgumentException("Ya existe una reparación con el código " + codigo.trim() + ".");
        }
        Tecnico tecnico = obtenerTecnico(idTecnico);
        EquipoReceptor receptor = obtenerEquipoReceptor(codigoReceptor);
        ComponenteRecuperado componente = obtenerComponente(codigoComponente);
        Reparacion reparacion = new Reparacion(codigo, tecnico, receptor, componente);
        reparaciones.add(reparacion);
        return reparacion;
    }

    public Reparacion finalizarReparacion(String codigo, boolean exitosa, String observacion) {
        Reparacion reparacion = buscarReparacion(codigo);
        if (reparacion == null) {
            throw new IllegalArgumentException("No existe una reparación con el código " + codigo + ".");
        }
        reparacion.finalizar(exitosa, observacion);
        return reparacion;
    }

    // Búsquedas (devuelven null si no encuentran)

    public Persona buscarPersona(String id) {
        if (id == null) {
            return null;
        }
        for (Persona persona : personas) {
            if (persona.getId().equalsIgnoreCase(id.trim())) {
                return persona;
            }
        }
        return null;
    }

    public Equipo buscarEquipo(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (Equipo equipo : equipos) {
            if (equipo.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return equipo;
            }
        }
        return null;
    }

    public ComponenteRecuperado buscarComponente(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (ComponenteRecuperado componente : componentes) {
            if (componente.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return componente;
            }
        }
        return null;
    }

    public Reparacion buscarReparacion(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (Reparacion reparacion : reparaciones) {
            if (reparacion.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return reparacion;
            }
        }
        return null;
    }

    // Búsquedas por tipo (lanzan excepción si no encuentran)

    public Donante obtenerDonante(String id) {
        Persona persona = buscarPersona(id);
        if (persona instanceof Donante) {
            return (Donante) persona;
        }
        throw new IllegalArgumentException("No existe un donante con el id " + id + ".");
    }

    public Tecnico obtenerTecnico(String id) {
        Persona persona = buscarPersona(id);
        if (persona instanceof Tecnico) {
            return (Tecnico) persona;
        }
        throw new IllegalArgumentException("No existe un técnico con el id " + id + ".");
    }

    public EquipoDonante obtenerEquipoDonante(String codigo) {
        Equipo equipo = buscarEquipo(codigo);
        if (equipo instanceof EquipoDonante) {
            return (EquipoDonante) equipo;
        }
        throw new IllegalArgumentException("No existe un equipo donante con el código " + codigo + ".");
    }

    public EquipoReceptor obtenerEquipoReceptor(String codigo) {
        Equipo equipo = buscarEquipo(codigo);
        if (equipo instanceof EquipoReceptor) {
            return (EquipoReceptor) equipo;
        }
        throw new IllegalArgumentException("No existe un equipo receptor con el código " + codigo + ".");
    }

    public ComponenteRecuperado obtenerComponente(String codigo) {
        ComponenteRecuperado componente = buscarComponente(codigo);
        if (componente == null) {
            throw new IllegalArgumentException("No existe un componente con el código " + codigo + ".");
        }
        return componente;
    }

    //  Validaciones de códigos repetidos

    private void validarIdPersonaNuevo(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El id es obligatorio.");
        }
        if (buscarPersona(id) != null) {
            throw new IllegalArgumentException("Ya existe una persona con el id " + id.trim() + ".");
        }
    }

    private void validarCodigoEquipoNuevo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        if (buscarEquipo(codigo) != null) {
            throw new IllegalArgumentException("Ya existe un equipo con el código " + codigo.trim() + ".");
        }
    }

    //  Getters

    public List<Persona> getPersonas() {
        return new ArrayList<>(personas);
    }

    public List<Equipo> getEquipos() {
        return new ArrayList<>(equipos);
    }

    public List<ComponenteRecuperado> getComponentes() {
        return new ArrayList<>(componentes);
    }

    public List<Reparacion> getReparaciones() {
        return new ArrayList<>(reparaciones);
    }

    public List<Tecnico> getTecnicosDisponibles() {
        List<Tecnico> disponibles = new ArrayList<>();
        for (Persona persona : personas) {
            if (persona instanceof Tecnico) {
                Tecnico tecnico = (Tecnico) persona;
                if (tecnico.isDisponible()) {
                    disponibles.add(tecnico);
                }
            }
        }
        return disponibles;
    }
}
