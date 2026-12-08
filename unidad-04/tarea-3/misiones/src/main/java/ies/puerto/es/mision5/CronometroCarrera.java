package ies.puerto.es.mision5;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa el cronometro de una contrarreloj que cuenta vueltas y guarda el mejor tiempo.
 * @author ahdodev
 * @version 1.0.0
 */
public final class CronometroCarrera {
    private final String id;
    private int vueltas;
    private int mejorTiempo;

    /**
     * Crea un cronometro con un id aleatorio, sin vueltas y con mejor tiempo 0.
     */
    public CronometroCarrera() {
        id = UUID.randomUUID().toString();
        vueltas = 0;
        mejorTiempo = 0;
    }

    /**
     * Crea un cronometro con el id que le paso, sin vueltas y con mejor tiempo 0.
     * @param id identificador del cronometro
     * @throws IllegalArgumentException si el id es null o esta en blanco
     */
    public CronometroCarrera(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        this.id = id;
        vueltas = 0;
        mejorTiempo = 0;
    }

    /**
     * Crea un cronometro con todos sus datos comprobando que cuadren.
     * Sin vueltas el mejor tiempo es 0 y con vueltas tiene que ser positivo.
     * @param id identificador del cronometro
     * @param vueltas vueltas dadas, no puede ser negativo
     * @param mejorTiempo mejor tiempo en segundos
     * @throws IllegalArgumentException si el id esta vacio, las vueltas son negativas
     *     o el mejor tiempo no cuadra con las vueltas
     */
    public CronometroCarrera(String id, int vueltas, int mejorTiempo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (vueltas < 0) {
            throw new IllegalArgumentException("Las vueltas no pueden ser negativas");
        }
        // sin vueltas no puede haber tiempo
        if (vueltas == 0 && mejorTiempo != 0) {
            throw new IllegalArgumentException("Sin vueltas el mejor tiempo tiene que ser 0");
        }
        // con vueltas el tiempo tiene que ser positivo
        if (vueltas > 0 && mejorTiempo <= 0) {
            throw new IllegalArgumentException("Con vueltas el mejor tiempo tiene que ser positivo");
        }
        this.id = id;
        this.vueltas = vueltas;
        this.mejorTiempo = mejorTiempo;
    }

    /**
     * Apunta una vuelta y actualiza el mejor tiempo si es la mas rapida.
     * @param segundos tiempo de la vuelta, tiene que ser positivo
     * @throws IllegalArgumentException si los segundos son cero o negativos
     */
    public void registrarVuelta(int segundos) {
        if (segundos <= 0) {
            throw new IllegalArgumentException("Los segundos tienen que ser positivos");
        }
        // la primera vuelta siempre es la mejor
        if (vueltas == 0 || segundos < mejorTiempo) {
            mejorTiempo = segundos;
        }
        vueltas++;
    }

    /**
     * Devuelve las vueltas que lleva.
     * @return numero de vueltas
     */
    public int getVueltas() {
        return vueltas;
    }

    /**
     * Devuelve el mejor tiempo, que es 0 si todavia no hay vueltas.
     * @return mejor tiempo en segundos
     */
    public int getMejorTiempo() {
        return mejorTiempo;
    }

    /**
     * Compara dos cronometros por su id.
     * @param otro objeto con el que se compara
     * @return true si es un cronometro con el mismo id
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        CronometroCarrera cronometro = (CronometroCarrera) otro;
        return Objects.equals(id, cronometro.id);
    }

    /**
     * Calcula el hash con el id, igual que equals.
     * @return codigo hash del cronometro
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Devuelve el cronometro en texto con su id, sus vueltas y su mejor tiempo.
     * @return texto con los datos del cronometro
     */
    @Override
    public String toString() {
        return "CronometroCarrera{id=" + id + ", vueltas=" + vueltas + ", mejorTiempo=" + mejorTiempo + "}";
    }
}