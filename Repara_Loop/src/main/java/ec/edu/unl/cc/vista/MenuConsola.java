package ec.edu.unl.cc.vista;

import ec.edu.unl.cc.dominio.ComponenteRecuperado;
import ec.edu.unl.cc.dominio.Donante;
import ec.edu.unl.cc.dominio.Equipo;
import ec.edu.unl.cc.dominio.EquipoDonante;
import ec.edu.unl.cc.dominio.EquipoReceptor;
import ec.edu.unl.cc.dominio.Persona;
import ec.edu.unl.cc.dominio.Reparacion;
import ec.edu.unl.cc.dominio.Tecnico;
import ec.edu.unl.cc.negocio.GestorReparaciones;

import java.util.List;
import java.util.Scanner;

/**
 * Interfaz de texto de ReparaLoop.
 * Escenario 1 (RF01, RF02, RF03): donación y recuperación de componentes.
 * Escenario 2 (RF04, RF05, RF06): reparación de un equipo receptor.
 */
public class MenuConsola {

    public static final int SALIR_DEL_SISTEMA = 0;

    private final Scanner scanner;
    private final GestorReparaciones gestorReparaciones;
    private int opcionSeleccionada;

    public MenuConsola() {
        scanner = new Scanner(System.in);
        gestorReparaciones = new GestorReparaciones();
        opcionSeleccionada = -1;
    }

    public static void main(String[] args) {
        MenuConsola menu = new MenuConsola();
        menu.iniciar();
    }

    public void iniciar() {
        do {
            mostrarMenuPrincipal();
            opcionSeleccionada = leerEntradaEntera("Seleccione una opción: ");
            ejecutarOpcion(opcionSeleccionada);
        } while (opcionSeleccionada != SALIR_DEL_SISTEMA);
        scanner.close();
    }

    public void mostrarMenuPrincipal() {
        System.out.println();
        System.out.println("================= REPARALOOP =================");
        System.out.println("--- Escenario 1: Donación y recuperación ---");
        System.out.println(" 1. Registrar donante");
        System.out.println(" 2. Registrar equipo donante");
        System.out.println(" 3. Registrar componente recuperado");
        System.out.println("--- Escenario 2: Reparación de un equipo ---");
        System.out.println(" 4. Registrar técnico");
        System.out.println(" 5. Registrar equipo receptor");
        System.out.println(" 6. Ver componentes compatibles con un equipo");
        System.out.println(" 7. Registrar reparación");
        System.out.println(" 8. Finalizar reparación");
        System.out.println("--- Consultas ---");
        System.out.println(" 9. Listar personas (donantes y técnicos)");
        System.out.println("10. Listar equipos (donantes y receptores)");
        System.out.println("11. Listar componentes y reparaciones");
        System.out.println("12. Cargar datos de ejemplo");
        System.out.println(" " + SALIR_DEL_SISTEMA + ". Salir");
    }

    /**
     * Ejecuta la opción elegida. Las excepciones de las reglas del negocio se capturan aquí
     * para mostrar el mensaje y volver al menú sin cerrar el programa.
     */
    public void ejecutarOpcion(int opcion) {
        try {
            switch (opcion) {
                case 1:
                    registrarDonante();
                    break;
                case 2:
                    registrarEquipoDonante();
                    break;
                case 3:
                    registrarComponente();
                    break;
                case 4:
                    registrarTecnico();
                    break;
                case 5:
                    registrarEquipoReceptor();
                    break;
                case 6:
                    mostrarCompatibles();
                    break;
                case 7:
                    registrarReparacion();
                    break;
                case 8:
                    finalizarReparacion();
                    break;
                case 9:
                    listarPersonas();
                    break;
                case 10:
                    listarEquipos();
                    break;
                case 11:
                    listarComponentesYReparaciones();
                    break;
                case 12:
                    cargarDatosDeEjemplo();
                    break;
                case SALIR_DEL_SISTEMA:
                    mostrarMensaje("Programa finalizado.");
                    break;
                default:
                    mostrarError("Opción no válida. Elija un número del menú.");
            }
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (IllegalStateException e) {
            mostrarError(e.getMessage());
        }
    }

    // Lectura de datos

    public String leerEntradaTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    /**
     * Pide un número entero. Si el usuario escribe letras, se captura
     * NumberFormatException y se vuelve a pedir el dato.
     */
    public int leerEntradaEntera(String mensaje) {
        while (true) {
            String texto = leerEntradaTexto(mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                mostrarError("Debe ingresar un número entero. Usted escribió: \"" + texto + "\"");
            }
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.out.println("ERROR: " + mensaje);
    }

    // Lectura de datos validos
    // Cada método repite la pregunta hasta que el dato sea correcto.

    private String leerTextoObligatorio(String mensaje) {
        while (true) {
            String texto = leerEntradaTexto(mensaje);
            if (!texto.isEmpty()) {
                return texto;
            }
            mostrarError("Este dato es obligatorio. Intente de nuevo.");
        }
    }

    private int leerEnteroMinimo(String mensaje, int minimo) {
        while (true) {
            int numero = leerEntradaEntera(mensaje);
            if (numero >= minimo) {
                return numero;
            }
            mostrarError("El valor debe ser mayor o igual a " + minimo + ". Intente de nuevo.");
        }
    }

    /** Pide una respuesta de sí o no con 1 o 0. */
    private boolean leerSiNo(String mensaje) {
        while (true) {
            int numero = leerEntradaEntera(mensaje + " (1 = sí, 0 = no): ");
            if (numero == 1) {
                return true;
            }
            if (numero == 0) {
                return false;
            }
            mostrarError("Solo puede ingresar 1 o 0. Intente de nuevo.");
        }
    }

    private String leerTelefono() {
        while (true) {
            String texto = leerEntradaTexto("Teléfono (10 dígitos): ");
            try {
                return Persona.validarTelefono(texto);
            } catch (IllegalArgumentException e) {
                mostrarError(e.getMessage() + " Intente de nuevo.");
            }
        }
    }

    private String leerCorreo() {
        while (true) {
            String texto = leerEntradaTexto("Correo: ");
            try {
                return Persona.validarCorreo(texto);
            } catch (IllegalArgumentException e) {
                mostrarError(e.getMessage() + " Intente de nuevo.");
            }
        }
    }

    /** Pide un código que todavía no esté registrado (para registrar algo nuevo). */
    private String leerCodigoNuevo(String mensaje, String tipo) {
        while (true) {
            String codigo = leerTextoObligatorio(mensaje);
            if (!existeRegistro(tipo, codigo)) {
                return codigo;
            }
            mostrarError("Ya existe un registro de " + tipo + " con el código " + codigo + ". Ingrese otro.");
        }
    }

    /** Pide un código que ya esté registrado (para usar algo que existe). */
    private String leerCodigoExistente(String mensaje, String tipo) {
        while (true) {
            String codigo = leerTextoObligatorio(mensaje);
            if (existeRegistro(tipo, codigo)) {
                return codigo;
            }
            mostrarError("No existe un registro de " + tipo + " con el código " + codigo + ". Intente de nuevo.");
        }
    }

    /**
     * Revisa si un código ya está registrado.
     * Con instanceof se distingue el tipo real del objeto guardado en la lista de la superclase.
     */
    private boolean existeRegistro(String tipo, String codigo) {
        switch (tipo) {
            case "persona":
                return gestorReparaciones.buscarPersona(codigo) != null;
            case "donante":
                return gestorReparaciones.buscarPersona(codigo) instanceof Donante;
            case "técnico":
                return gestorReparaciones.buscarPersona(codigo) instanceof Tecnico;
            case "equipo":
                return gestorReparaciones.buscarEquipo(codigo) != null;
            case "equipo donante":
                return gestorReparaciones.buscarEquipo(codigo) instanceof EquipoDonante;
            case "equipo receptor":
                return gestorReparaciones.buscarEquipo(codigo) instanceof EquipoReceptor;
            case "componente":
                return gestorReparaciones.buscarComponente(codigo) != null;
            case "reparación":
                return gestorReparaciones.buscarReparacion(codigo) != null;
            default:
                throw new IllegalArgumentException("Tipo de registro desconocido: " + tipo);
        }
    }

    // ESCENARIO 1

    // RF01
    private void registrarDonante() {
        mostrarMensaje("--- Registrar donante ---");
        String id = leerCodigoNuevo("Id: ", "persona");
        String nombre = leerTextoObligatorio("Nombre completo: ");
        String telefono = leerTelefono();
        String correo = leerCorreo();
        String direccion = leerTextoObligatorio("Dirección: ");
        Donante donante = gestorReparaciones.registrarDonante(id, nombre, telefono, correo, direccion);
        mostrarMensaje("Donante registrado: " + donante.mostrarDatos());
    }

    // RF02
    private void registrarEquipoDonante() {
        mostrarMensaje("--- Registrar equipo donante ---");
        if (!hayPersonasDelTipo("donante")) {
            throw new IllegalStateException("Primero debe registrar al menos un donante.");
        }
        String idDonante = leerCodigoExistente("Id del donante: ", "donante");
        String codigo = leerCodigoNuevo("Código del equipo: ", "equipo");
        String marca = leerTextoObligatorio("Marca: ");
        String modelo = leerTextoObligatorio("Modelo: ");
        String diagnostico = leerTextoObligatorio("Diagnóstico: ");
        EquipoDonante equipo = gestorReparaciones.registrarEquipoDonante(codigo, marca, modelo, diagnostico, idDonante);
        mostrarMensaje("Equipo donante registrado: " + equipo.describirEstado());
    }

    // RF03
    private void registrarComponente() {
        mostrarMensaje("--- Registrar componente recuperado ---");
        if (!hayEquiposDelTipo("equipo donante")) {
            throw new IllegalStateException("Primero debe registrar al menos un equipo donante.");
        }
        String codigoEquipo = leerCodigoExistente("Código del equipo donante: ", "equipo donante");
        String codigo = leerCodigoNuevo("Código del componente: ", "componente");
        String tipo = leerTextoObligatorio("Tipo (RAM, Disco, Fuente...): ");
        int capacidad = leerEnteroMinimo("Capacidad: ", ComponenteRecuperado.CAPACIDAD_MINIMA);
        String interfaz = leerTextoObligatorio("Interfaz: ");
        boolean aprobo = leerSiNo("¿Aprobó la prueba de funcionamiento?");
        ComponenteRecuperado componente = gestorReparaciones.registrarComponente(codigo, tipo, capacidad,
                interfaz, aprobo, codigoEquipo);
        mostrarMensaje("Componente registrado: " + componente);
    }

    //  ESCENARIO 2

    // RF05
    private void registrarTecnico() {
        mostrarMensaje("--- Registrar técnico ---");
        String id = leerCodigoNuevo("Id: ", "persona");
        String nombre = leerTextoObligatorio("Nombre completo: ");
        String telefono = leerTelefono();
        String correo = leerCorreo();
        String especialidad = leerTextoObligatorio("Especialidad: ");
        Tecnico tecnico = gestorReparaciones.registrarTecnico(id, nombre, telefono, correo, especialidad);
        mostrarMensaje("Técnico registrado: " + tecnico.mostrarDatos());
    }

    // RF04
    private void registrarEquipoReceptor() {
        mostrarMensaje("--- Registrar equipo receptor ---");
        String codigo = leerCodigoNuevo("Código: ", "equipo");
        String marca = leerTextoObligatorio("Marca: ");
        String modelo = leerTextoObligatorio("Modelo: ");
        String tipo = leerTextoObligatorio("Tipo de componente que necesita: ");
        int capacidadMinima = leerEnteroMinimo("Capacidad mínima requerida: ", ComponenteRecuperado.CAPACIDAD_MINIMA);
        EquipoReceptor receptor = gestorReparaciones.registrarEquipoReceptor(codigo, marca, modelo, tipo, capacidadMinima);
        mostrarMensaje("Equipo receptor registrado: " + receptor.describirEstado());
    }

    // RF04
    private void mostrarCompatibles() {
        mostrarMensaje("--- Componentes compatibles ---");
        if (!hayEquiposDelTipo("equipo receptor")) {
            throw new IllegalStateException("Primero debe registrar al menos un equipo receptor.");
        }
        String codigo = leerCodigoExistente("Código del equipo receptor: ", "equipo receptor");
        mostrarListaCompatibles(codigo);
    }

    // RF06
    private void registrarReparacion() {
        mostrarMensaje("--- Registrar reparación ---");
        List<Tecnico> disponibles = gestorReparaciones.getTecnicosDisponibles();
        if (disponibles.isEmpty()) {
            throw new IllegalStateException("No hay técnicos disponibles. Registre un técnico o finalice una reparación.");
        }
        if (!hayEquiposDelTipo("equipo receptor")) {
            throw new IllegalStateException("Primero debe registrar al menos un equipo receptor.");
        }
        String codigo = leerCodigoNuevo("Código de la reparación: ", "reparación");

        mostrarMensaje("Técnicos disponibles:");
        for (Tecnico tecnico : disponibles) {
            mostrarMensaje("  " + tecnico.mostrarDatos());
        }
        String idTecnico = leerCodigoExistente("Id del técnico: ", "técnico");

        String codigoReceptor = leerCodigoExistente("Código del equipo receptor: ", "equipo receptor");
        mostrarListaCompatibles(codigoReceptor);
        String codigoComponente = leerCodigoExistente("Código del componente a instalar: ", "componente");

        Reparacion reparacion = gestorReparaciones.registrarReparacion(codigo, idTecnico, codigoReceptor, codigoComponente);
        mostrarMensaje("Reparación registrada: " + reparacion);
    }

    // RF06
    private void finalizarReparacion() {
        mostrarMensaje("--- Finalizar reparación ---");
        if (gestorReparaciones.getReparaciones().isEmpty()) {
            throw new IllegalStateException("Todavía no hay reparaciones registradas.");
        }
        String codigo = leerCodigoExistente("Código de la reparación: ", "reparación");
        boolean exitosa = leerSiNo("¿La reparación fue exitosa?");
        String observacion = leerTextoObligatorio("Observación: ");
        Reparacion reparacion = gestorReparaciones.finalizarReparacion(codigo, exitosa, observacion);
        mostrarMensaje("Reparación finalizada: " + reparacion);
        mostrarMensaje("Equipo: " + reparacion.getEquipoReceptor().describirEstado());
        if (!exitosa) {
            mostrarMensaje("El componente " + reparacion.getComponente().getCodigo() + " volvió a quedar disponible.");
        }
    }

    // CONSULTAS (POLIMORFISMO)

    /**
     * Recorre la lista de la superclase Persona. Cada objeto ejecuta su propia versión
     * de mostrarDatos(): el Donante muestra su dirección y el Técnico su especialidad.
     */
    private void listarPersonas() {
        mostrarMensaje("--- Personas registradas ---");
        List<Persona> personas = gestorReparaciones.getPersonas();
        if (personas.isEmpty()) {
            mostrarMensaje("No hay personas registradas.");
        }
        for (Persona persona : personas) {
            mostrarMensaje(persona.mostrarDatos());
        }
    }

    /**
     * Recorre la lista de la superclase Equipo. Cada objeto ejecuta su propia versión
     * de describirEstado().
     */
    private void listarEquipos() {
        mostrarMensaje("--- Equipos registrados ---");
        List<Equipo> equipos = gestorReparaciones.getEquipos();
        if (equipos.isEmpty()) {
            mostrarMensaje("No hay equipos registrados.");
        }
        for (Equipo equipo : equipos) {
            mostrarMensaje(equipo.describirEstado());
        }
    }

    private void listarComponentesYReparaciones() {
        mostrarMensaje("--- Componentes recuperados ---");
        List<ComponenteRecuperado> componentes = gestorReparaciones.getComponentes();
        if (componentes.isEmpty()) {
            mostrarMensaje("No hay componentes registrados.");
        }
        for (ComponenteRecuperado componente : componentes) {
            mostrarMensaje(componente.toString());
        }
        mostrarMensaje("--- Reparaciones ---");
        List<Reparacion> reparaciones = gestorReparaciones.getReparaciones();
        if (reparaciones.isEmpty()) {
            mostrarMensaje("No hay reparaciones registradas.");
        }
        for (Reparacion reparacion : reparaciones) {
            mostrarMensaje(reparacion.toString());
        }
    }

    /** Registra datos de prueba para demostrar los escenarios sin escribir todo a mano. */
    private void cargarDatosDeEjemplo() {
        if (!gestorReparaciones.getPersonas().isEmpty() || !gestorReparaciones.getEquipos().isEmpty()) {
            throw new IllegalStateException("Los datos de ejemplo solo se cargan cuando el sistema está vacío.");
        }
        gestorReparaciones.registrarDonante("D01", "Ana Torres", "0991234567", "ana@mail.com", "Av. Universitaria, Loja");
        gestorReparaciones.registrarEquipoDonante("ED01", "HP", "ProBook 440", "No enciende la pantalla", "D01");
        gestorReparaciones.registrarComponente("C01", "RAM", 8, "DDR4", true, "ED01");
        gestorReparaciones.registrarComponente("C02", "Disco", 256, "SATA", true, "ED01");
        gestorReparaciones.registrarComponente("C03", "RAM", 4, "DDR4", false, "ED01");
        gestorReparaciones.registrarTecnico("T01", "Luis Jaramillo", "0987654321", "luis@mail.com", "Computadoras portátiles");
        gestorReparaciones.registrarEquipoReceptor("ER01", "Lenovo", "IdeaPad 3", "RAM", 8);
        mostrarMensaje("Datos de ejemplo cargados: 1 donante, 1 técnico, 2 equipos y 3 componentes.");
    }

    //  AUXILIARES

    private void mostrarListaCompatibles(String codigoReceptor) {
        List<ComponenteRecuperado> compatibles = gestorReparaciones.buscarCompatibles(codigoReceptor);
        if (compatibles.isEmpty()) {
            mostrarMensaje("No hay componentes compatibles y disponibles para este equipo.");
        } else {
            mostrarMensaje("Componentes compatibles y disponibles:");
            for (ComponenteRecuperado componente : compatibles) {
                mostrarMensaje("  " + componente);
            }
        }
    }

    private boolean hayPersonasDelTipo(String tipo) {
        for (Persona persona : gestorReparaciones.getPersonas()) {
            if (existeRegistro(tipo, persona.getId())) {
                return true;
            }
        }
        return false;
    }

    private boolean hayEquiposDelTipo(String tipo) {
        for (Equipo equipo : gestorReparaciones.getEquipos()) {
            if (existeRegistro(tipo, equipo.getCodigo())) {
                return true;
            }
        }
        return false;
    }
}
