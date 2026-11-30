package mision04;

import java.util.Objects;

/**
 * Representa el monedero de un jugador, que empieza con 100 monedas.
 * @author ahdodev
 * @version 1.0.1
 */
public class Monedero {
    /** Propietario del monedero, sirve para identificarlo. */
    private String propietario;
    /** Monedas que tiene, nunca puede ser negativo. */
    private int monedas;

    /**
     * Crea un monedero con 100 monedas.
     * @param propietario nombre del propietario
     * @throws IllegalArgumentException si el propietario es nulo o esta vacio
     */
    public Monedero(String propietario) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario no puede estar vacío");
        }
        this.propietario = propietario;
        this.monedas = 100;
    }

    /**
     * Suma monedas si la cantidad es positiva.
     * @param cantidad monedas que gana
     */
    public void ganarMonedas(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad no válida");
            return;
        }
        monedas = monedas + cantidad;
    }

    /**
     * Resta monedas si la cantidad es positiva y hay saldo suficiente.
     * @param cantidad monedas que gasta
     */
    public void gastarMonedas(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad no válida");
            return;
        }
        // no puede gastar mas de lo que tiene
        if (cantidad > monedas) {
            System.out.println("Compra rechazada");
            return;
        }
        monedas = monedas - cantidad;
    }

    /**
     * Consulta las monedas que tiene.
     * @return monedas actuales
     */
    public int getMonedas() {
        return monedas;
    }

    /**
     * Devuelve un texto con todos los datos del monedero.
     * @return texto con propietario y monedas
     */
    @Override
    public String toString() {
        return propietario + " | Monedas: " + monedas;
    }

    /**
     * Compara dos monederos por su propietario.
     * @param object objeto con el que se compara
     * @return true si es un monedero del mismo propietario
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Monedero otro = (Monedero) object;
        return Objects.equals(propietario, otro.propietario);
    }

    /**
     * Calcula el codigo hash con el propietario, igual que equals.
     * @return codigo hash del monedero
     */
    @Override
    public int hashCode() {
        return Objects.hash(propietario);
    }
}

