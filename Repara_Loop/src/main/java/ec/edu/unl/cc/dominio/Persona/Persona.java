package ec.edu.unl.cc.dominio;

/**
 * Superclase abstracta con los datos comunes de las personas del sistema.
 * crea Donantes o Tecnicos.
 */
public abstract class Persona {

    private final String id;
    private String nombreCompleto;
    private String telefono;
    private String correo;

    public Persona(String id, String nombreCompleto, String telefono, String correo) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El id es obligatorio.");
        }
        this.id = id.trim();
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setCorreo(correo);
    }

    //  Métodos abstractos: cada subclase los implementa a su manera

    /** Devuelve el rol de la persona dentro de ReparaLoop. */
    public abstract String obtenerRol();

    /** Devuelve la información completa de la persona según su tipo. */
    public abstract String mostrarDatos();

    //  Método protegido: lo usan las subclases

    /** Datos generales que comparten todas las personas. */
    protected String datosBasicos() {
        return "[" + obtenerRol() + "] " + id + " - " + nombreCompleto
                + " | Tel: " + telefono + " | Correo: " + correo;
    }

    // Validaciones

    public static String validarTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio.");
        }
        telefono = telefono.trim();

        if (telefono.length() != 10) {
            throw new IllegalArgumentException("El teléfono debe tener 10 dígitos.");
        }
        for (int i = 0; i < telefono.length(); i++) {
            char c = telefono.charAt(i);
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("El teléfono solo debe contener números.");
            }
        }
        return telefono;
    }

    public static String validarCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }
        correo = correo.trim();

        if (!correo.contains("@")) {
            throw new IllegalArgumentException("El correo debe contener el símbolo @.");
        }
        return correo;
    }

    // Getters

    public String getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    // Setters con validación

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public void setTelefono(String telefono) {
        this.telefono = validarTelefono(telefono);
    }

    public void setCorreo(String correo) {
        this.correo = validarCorreo(correo);
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
