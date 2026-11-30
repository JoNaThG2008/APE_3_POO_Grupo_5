package ec.edu.unl.cc.vista;

import ec.edu.unl.cc.dominio.Donante;
import ec.edu.unl.cc.dominio.Equipo;
import ec.edu.unl.cc.dominio.EquipoDonante;
import ec.edu.unl.cc.dominio.EquipoReceptor;
import ec.edu.unl.cc.dominio.Persona;
import ec.edu.unl.cc.dominio.Tecnico;

import java.util.ArrayList;
import java.util.List;

/**
 * Prueba polimórfica pedida en la guía: objetos de distintas subclases guardados en la misma
 * lista tipada con la superclase, y cada uno responde a su manera al mismo método.
 */
public class PruebaPolimorfica {

    public static void main(String[] args) {
        Donante donante = new Donante("D01", "Ana Torres", "0991234567", "ana@mail.com", "Av. Universitaria, Loja");
        Tecnico tecnico = new Tecnico("T01", "Luis Jaramillo", "0987654321", "luis@mail.com", "Computadoras portátiles");

        // Una sola lista de la superclase con objetos de dos subclases
        List<Persona> personas = new ArrayList<>();
        personas.add(donante);
        personas.add(tecnico);

        System.out.println("=== Prueba polimórfica: List<Persona> ===");
        for (Persona persona : personas) {
            System.out.println(persona.mostrarDatos());
        }

        EquipoDonante equipoDonante = new EquipoDonante("ED01", "HP", "ProBook 440", "No enciende la pantalla", donante);
        EquipoReceptor equipoReceptor = new EquipoReceptor("ER01", "Lenovo", "IdeaPad 3", "RAM", 8);

        List<Equipo> equipos = new ArrayList<>();
        equipos.add(equipoDonante);
        equipos.add(equipoReceptor);

        System.out.println();
        System.out.println("=== Prueba polimórfica: List<Equipo> ===");
        for (Equipo equipo : equipos) {
            System.out.println(equipo.describirEstado());
        }

    }
}
