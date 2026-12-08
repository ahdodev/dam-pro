package ies.puerto.es.mision6;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un personaje con una barra de vida que baja con el danio y sube al curarse.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Personaje {
    private final String id;
    private final String nombre;
    private int vida;
    private final int vidaMaxima;

    /**
     * Crea un personaje con un id aleatorio y la vida llena de 100.
     */
    public Personaje() {
        id = UUID.randomUUID().toString();
        nombre = "Personaje";
        vida = 100;
        vidaMaxima = 100;
    }

    /**
     * Crea un personaje con el id que le paso y la vida llena de 100.
     * @param id identificador del personaje
     * @throws IllegalArgumentException si el id es null o esta en blanco
     */
    public Personaje(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        this.id = id;
        nombre = "Personaje";
        vida = 100;
        vidaMaxima = 100;
    }

    /**
     * Crea un personaje con la vida llena y una vida maxima propia.
     * @param id identificador del personaje
     * @param nombre nombre del personaje
     * @param vidaMaxima vida maxima, tiene que ser positiva
     * @throws IllegalArgumentException si el id o el nombre estan vacios o la vida maxima no es positiva
     */
    public Personaje(String id, String nombre, int vidaMaxima) {
        this(id, nombre, vidaMaxima, vidaMaxima);
    }

    /**
     * Crea un personaje con todos sus datos comprobando la vida.
     * @param id identificador del personaje
     * @param nombre nombre del personaje
     * @param vida vida inicial, entre 0 y la maxima
     * @param vidaMaxima vida maxima, tiene que ser positiva
     * @throws IllegalArgumentException si el id o el nombre estan vacios, la maxima no es positiva
     *     o la vida no esta entre 0 y la maxima
     */
    public Personaje(String id, String nombre, int vida, int vidaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida maxima tiene que ser positiva");
        }
        if (vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException("La vida tiene que estar entre 0 y la maxima");
        }
        this.id = id;
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vidaMaxima;
    }

    /**
     * Quita vida al personaje sin bajar de 0.
     * @param puntos danio que recibe, tiene que ser positivo
     * @throws IllegalArgumentException si los puntos son cero o negativos
     */
    public void recibirDanio(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("El danio tiene que ser positivo");
        }
        // Math.max para que no baje de 0
        vida = Math.max(0, vida - puntos);
    }

    /**
     * Cura al personaje sin pasarse de la vida maxima, pero solo si sigue vivo.
     * @param puntos vida que recupera, tiene que ser positiva
     * @return true si se ha curado, false si estaba a 0 y no se puede curar
     * @throws IllegalArgumentException si los puntos son cero o negativos
     */
    public boolean curar(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("La curacion tiene que ser positiva");
        }
        // si esta a 0 ya no se puede curar
        if (vida == 0) {
            return false;
        }
        // miro lo que falta para llenar en vez de sumar, asi no se desborda
        if (puntos >= vidaMaxima - vida) {
            vida = vidaMaxima;
            return true;
        }
        vida = vida + puntos;
        return true;
    }

    /**
     * Devuelve la vida que le queda.
     * @return vida actual
     */
    public int getVida() {
        return vida;
    }

    /**
     * Dice si el personaje sigue vivo.
     * @return true si tiene mas de 0 de vida, false si esta a 0
     */
    public boolean estaActivo() {
        return vida > 0;
    }

    /**
     * Compara dos personajes por su id.
     * @param otro objeto con el que se compara
     * @return true si es un personaje con el mismo id
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Personaje personaje = (Personaje) otro;
        return Objects.equals(id, personaje.id);
    }

    /**
     * Calcula el hash con el id, igual que equals.
     * @return codigo hash del personaje
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Devuelve el personaje en texto con su id y su vida.
     * @return texto con los datos del personaje
     */
    @Override
    public String toString() {
        return "Personaje{id=" + id + ", nombre=" + nombre + ", vida=" + vida + ", vidaMaxima=" + vidaMaxima + "}";
    }
}