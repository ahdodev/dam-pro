package mision05;

import java.util.Objects;

/**
 * Representa el perfil de un jugador con su nivel y su experiencia.
 * @author ahdodev
 */
public class PerfilJugador {
    private String nombre;
    private int nivel;
    private int experiencia;

    public PerfilJugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
        this.nivel = 1;
        this.experiencia = 0;
    }

    public void ganarExperiencia(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("XP no válida");
            return;
        }
        experiencia = experiencia + cantidad;
    }

    public void subirNivel() {
        if (experiencia < 100) {
            System.out.println("No se puede subir de nivel");
            return;
        }
        experiencia = experiencia - 100;
        nivel++;
        System.out.println("¡Has subido de nivel!");
    }

    public void mostrarPerfil() {
        System.out.println(nombre + " | Nivel: " + nivel + " | XP: " + experiencia);
    }

    @Override
    public String toString() {
        return nombre + " | Nivel: " + nivel + " | XP: " + experiencia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PerfilJugador otro = (PerfilJugador) obj;
        return Objects.equals(nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}


