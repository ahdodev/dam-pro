package mision03;

import java.util.Objects;

/**
 * Representa un jugador del videojuego.
 * @author ahdodev
 * @version 1.0.1
 */
public class Jugador {
    String nombre;
    int vida;

    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
        this.vida = 100;
    }

    public void recibirDanio(int cantidad) {
        vida = vida - cantidad;
    }

    public void curar(int cantidad) {
        vida = vida + cantidad;
    }

    public void mostrarVida() {
        System.out.println("Vida: " + vida);
    }

    @Override
    public String toString() {
        return nombre + "| Vida " + vida;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Jugador distinto = (Jugador) object;
        return Objects.equals(nombre, distinto.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}

