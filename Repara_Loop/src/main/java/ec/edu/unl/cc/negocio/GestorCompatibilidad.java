package ec.edu.unl.cc.negocio;

import ec.edu.unl.cc.dominio.ComponenteRecuperado;
import ec.edu.unl.cc.dominio.EquipoReceptor;

import java.util.ArrayList;
import java.util.List;

/**
 * Única responsabilidad: decidir qué componentes disponibles sirven para un equipo receptor.
 */
public class GestorCompatibilidad {

    public List<ComponenteRecuperado> buscarCompatibles(List<ComponenteRecuperado> componentes,
                                                        EquipoReceptor receptor) {
        if (componentes == null) {
            throw new IllegalArgumentException("La lista de componentes es obligatoria.");
        }
        if (receptor == null) {
            throw new IllegalArgumentException("El equipo receptor es obligatorio.");
        }
        List<ComponenteRecuperado> compatibles = new ArrayList<>();
        for (ComponenteRecuperado componente : componentes) {
            if (componente.isDisponible() && componente.esCompatible(receptor)) {
                compatibles.add(componente);
            }
        }
        return compatibles;
    }
}
