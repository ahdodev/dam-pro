package mision07;

import java.util.Objects;

/**
 * Representa una armadura que pierde resistencia al recibir golpes.
 * @author ahdodev
 * @version 1.0.1
 */
public class Armadura {
    private final String nombre;
    private int resistencia;

    public Armadura(String nombre, int resistencia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        if (resistencia < 0 || resistencia > 100) {
            throw new IllegalArgumentException("Resistencia no válido");
        }
        this.nombre = nombre;
        this.resistencia = resistencia;
    }

    public int recibirGolpe() {
        resistencia = Math.max(0, resistencia - 20);
        return resistencia;
    }

    @Override
    public String toString() {
        return nombre + " | resistencia: " + resistencia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Armadura otra = (Armadura) obj;
        return Objects.equals(nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}

