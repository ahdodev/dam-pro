package juego.mision05;

import java.util.Objects;

/**
 * Representa un familiar que acompania al jugador, con su nombre y su especie.
 * @author ahdodev
 * @version 1.0.0
 */
public class Familiar {
    /** Nombre del familiar, es lo que lo identifica y no cambia. */
    private final String nombre;
    /** Especie del familiar, por ejemplo cuervo o zorro. */
    private String especie;

    /**
     * Crea un familiar comprobando que el nombre y la especie no esten vacios.
     * @param nombre nombre del familiar
     * @param especie especie del familiar
     * @throws IllegalArgumentException si el nombre o la especie son null o estan en blanco
     */
    public Familiar(String nombre, String especie) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("La especie no puede estar vacia");
        }
        this.nombre = nombre;
        this.especie = especie;
    }

    /**
     * Muestra por pantalla la ficha del familiar.
     */
    public void mostrarFicha() {
        System.out.println(this);
    }

    /**
     * Devuelve la ficha del familiar con su nombre y su especie.
     * @return texto con la ficha del familiar
     */
    @Override
    public String toString() {
        return nombre + " | especie: " + especie;
    }

    /**
     * Compara dos familiares por su nombre, respetando mayusculas.
     * @param obj objeto con el que se compara
     * @return true si es un familiar con el mismo nombre
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Familiar otro = (Familiar) obj;
        return Objects.equals(nombre, otro.nombre);
    }

    /**
     * Calcula el codigo hash con el nombre, igual que en equals.
     * @return codigo hash del familiar
     */
    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

}