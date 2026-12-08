package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un avatar de un juego de plataformas que se mueve por casillas.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Avatar {
    private final String id;
    private final String nombre;
    private int x;
    private int y;

    /**
     * Crea un avatar con un id aleatorio en la casilla (0, 0).
     */
    public Avatar() {
        id = UUID.randomUUID().toString();
        nombre = "Avatar";
        x = 0;
        y = 0;
    }

    /**
     * Crea un avatar con el id que le paso en la casilla (0, 0).
     * @param id identificador del avatar
     * @throws IllegalArgumentException si el id es null o esta en blanco
     */
    public Avatar(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        this.id = id;
        nombre = "Avatar";
        x = 0;
        y = 0;
    }

    /**
     * Crea un avatar con todos sus datos.
     * @param id identificador del avatar
     * @param nombre nombre del avatar
     * @param x posicion horizontal
     * @param y posicion vertical
     * @throws IllegalArgumentException si el id o el nombre son null o estan en blanco
     */
    public Avatar(String id, String nombre, int x, int y) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.id = id;
        this.nombre = nombre;
        this.x = x;
        this.y = y;
    }

    /**
     * Mueve el avatar sumando los desplazamientos a su posicion.
     * @param desplazamientoX cuanto se mueve en horizontal
     * @param desplazamientoY cuanto se mueve en vertical
     */
    public void mover(int desplazamientoX, int desplazamientoY) {
        x = x + desplazamientoX;
        y = y + desplazamientoY;
    }

    /**
     * Mira si este avatar esta en la misma casilla que otro.
     * @param otro avatar con el que comparo la posicion
     * @return true si los dos estan en la misma casilla, false si no
     * @throws IllegalArgumentException si el otro avatar es null
     */
    public boolean comparteCasillaCon(Avatar otro) {
        if (otro == null) {
            throw new IllegalArgumentException("El otro avatar no puede ser null");
        }
        return x == otro.x && y == otro.y;
    }

    /**
     * Compara dos avatares por su id.
     * @param otro objeto con el que se compara
     * @return true si es un avatar con el mismo id
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Avatar avatar = (Avatar) otro;
        return Objects.equals(id, avatar.id);
    }

    /**
     * Calcula el hash con el id, igual que equals.
     * @return codigo hash del avatar
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Devuelve el avatar en texto con su id y su posicion.
     * @return texto con los datos del avatar
     */
    @Override
    public String toString() {
        return "Avatar{id=" + id + ", nombre=" + nombre + ", x=" + x + ", y=" + y + "}";
    }
}