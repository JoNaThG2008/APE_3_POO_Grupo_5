package ec.edu.unl.cc.dominio;

/**
 * Superclase abstracta con los datos comunes de los equipos del sistema.
 *  EquiposDonantes o EquiposReceptores.
 */
public abstract class Equipo {

    private final String codigo;
    private String marca;
    private String modelo;

    public Equipo(String codigo, String marca, String modelo) {
        this.codigo = validarTexto(codigo, "código");
        setMarca(marca);
        setModelo(modelo);
    }

    // Métodos abstractos: cada subclase los implementa a su manera

    // Devuelve el tipo de equipo. 
    public abstract String obtenerTipoEquipo();

    // Describe la situación actual del equipo según su tipo. 
    public abstract String describirEstado();

    //  Métodos protegidos: los usan las subclases

    // Datos generales que comparten todos los equipos. 
    protected String datosBasicos() {
        return "[" + obtenerTipoEquipo() + "] " + codigo + " - " + marca + " " + modelo;
    }

    // Revisa que un texto no esté vacío y lo devuelve sin espacios sobrantes. 
    protected String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
        }
        return valor.trim();
    }

    // Getters

    public String getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    //Setters con validación

    public void setMarca(String marca) {
        this.marca = validarTexto(marca, "marca");
    }

    public void setModelo(String modelo) {
        this.modelo = validarTexto(modelo, "modelo");
    }

    @Override
    public String toString() {
        return describirEstado();
    }
}
