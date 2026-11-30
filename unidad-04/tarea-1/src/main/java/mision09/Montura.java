package mision09;

import java.util.Objects;

/**
 * Representa una montura que gasta energia cada vez que viaja.
 * @author ahdodev
 */
public class Montura {
    private final String nombre;
    private int energia;

    public Montura(String nombre, int energia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("Energia no válido");
        }
        this.nombre = nombre;
        this.energia = energia;
    }

    public boolean viajar() {
        if (energia < 30) {
            return false;
        }
        energia = energia - 30;
        return true;
    }

    @Override
    public String toString() {
        return nombre + " | energia: " + energia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Montura otra = (Montura) obj;
        return Objects.equals(nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}

