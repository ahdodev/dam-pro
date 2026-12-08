package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un kart del garaje con su velocidad actual y su velocidad maxima.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Kart {
    private final String id;
    private final String nombre;
    private int velocidad;
    private final int velocidadMaxima;

    /**
     * Crea un kart basico con un id aleatorio, parado y con maxima 80.
     */
    public Kart() {
        id = UUID.randomUUID().toString();
        nombre = "Kart básico";
        velocidad = 0;
        velocidadMaxima = 80;
    }

    /**
     * Crea un kart basico con el id que le paso, parado y con maxima 80.
     * @param id identificador del kart
     * @throws IllegalArgumentException si el id es null o esta en blanco
     */
    public Kart(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        this.id = id;
        nombre = "Kart básico";
        velocidad = 0;
        velocidadMaxima = 80;
    }

    /**
     * Crea un kart parado con nombre y velocidad maxima propios.
     * @param id identificador del kart
     * @param nombre nombre del kart
     * @param velocidadMaxima velocidad maxima, tiene que ser positiva
     * @throws IllegalArgumentException si el id o el nombre estan vacios o la maxima no es positiva
     */
    public Kart(String id, String nombre, int velocidadMaxima) {
        this(id, nombre, 0, velocidadMaxima);
    }

    /**
     * Crea un kart con todos sus datos comprobando que tengan sentido.
     * @param id identificador del kart
     * @param nombre nombre del kart
     * @param velocidad velocidad inicial, entre 0 y la maxima
     * @param velocidadMaxima velocidad maxima, tiene que ser positiva
     * @throws IllegalArgumentException si el id o el nombre estan vacios, la maxima no es positiva
     *     o la velocidad no esta entre 0 y la maxima
     */
    public Kart(String id, String nombre, int velocidad, int velocidadMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (velocidadMaxima <= 0) {
            throw new IllegalArgumentException("La velocidad maxima tiene que ser positiva");
        }
        if (velocidad < 0 || velocidad > velocidadMaxima) {
            throw new IllegalArgumentException("La velocidad tiene que estar entre 0 y la maxima");
        }
        this.id = id;
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.velocidadMaxima = velocidadMaxima;
    }

    /**
     * Sube la velocidad sin pasarse de la maxima.
     * @param incremento cuanto quiero acelerar, tiene que ser positivo
     * @throws IllegalArgumentException si el incremento es cero o negativo
     */
    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException("El incremento tiene que ser positivo");
        }
        // miro lo que falta hasta la maxima en vez de sumar, asi no se desborda
        if (incremento >= velocidadMaxima - velocidad) {
            velocidad = velocidadMaxima;
            return;
        }
        velocidad = velocidad + incremento;
    }

    /**
     * Devuelve la velocidad actual del kart.
     * @return velocidad actual
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * Compara dos karts por su id.
     * @param otro objeto con el que se compara
     * @return true si es un kart con el mismo id
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Kart kart = (Kart) otro;
        return Objects.equals(id, kart.id);
    }

    /**
     * Calcula el hash con el id, igual que equals.
     * @return codigo hash del kart
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Devuelve el kart en texto con su id y su estado.
     * @return texto con los datos del kart
     */
    @Override
    public String toString() {
        return "Kart{id=" + id + ", nombre=" + nombre + ", velocidad=" + velocidad
                + ", velocidadMaxima=" + velocidadMaxima + "}";
    }
}