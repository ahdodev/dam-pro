package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un robot explorador que gasta y recarga la energia de su bateria.
 * @author ahdodev
 * @version 1.0.0
 */
public final class RobotExplorador {
    private final String id;
    private int energia;
    private final int energiaMaxima;

    /**
     * Crea un robot con un id aleatorio y la bateria llena de 10.
     */
    public RobotExplorador() {
        id = UUID.randomUUID().toString();
        energia = 10;
        energiaMaxima = 10;
    }

    /**
     * Crea un robot con el id que le paso y la bateria llena de 10.
     * @param id identificador del robot
     * @throws IllegalArgumentException si el id es null o esta en blanco
     */
    public RobotExplorador(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        this.id = id;
        energia = 10;
        energiaMaxima = 10;
    }

    /**
     * Crea un robot con la bateria llena y una capacidad propia.
     * @param id identificador del robot
     * @param energiaMaxima capacidad de la bateria, tiene que ser positiva
     * @throws IllegalArgumentException si el id esta vacio o la capacidad no es positiva
     */
    public RobotExplorador(String id, int energiaMaxima) {
        this(id, energiaMaxima, energiaMaxima);
    }

    /**
     * Crea un robot con todos sus datos comprobando la bateria.
     * @param id identificador del robot
     * @param energia energia inicial, entre 0 y la capacidad
     * @param energiaMaxima capacidad de la bateria, tiene que ser positiva
     * @throws IllegalArgumentException si el id esta vacio, la capacidad no es positiva
     *     o la energia no esta entre 0 y la capacidad
     */
    public RobotExplorador(String id, int energia, int energiaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (energiaMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad tiene que ser positiva");
        }
        if (energia < 0 || energia > energiaMaxima) {
            throw new IllegalArgumentException("La energia tiene que estar entre 0 y la capacidad");
        }
        this.id = id;
        this.energia = energia;
        this.energiaMaxima = energiaMaxima;
    }

    /**
     * Gasta energia si hay suficiente.
     * @param cantidad energia que se quiere gastar, tiene que ser positiva
     * @return true si se ha gastado, false si no habia energia suficiente
     * @throws IllegalArgumentException si la cantidad es cero o negativa
     */
    public boolean consumirEnergia(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad tiene que ser positiva");
        }
        // si no llega no gasto nada
        if (cantidad > energia) {
            return false;
        }
        energia = energia - cantidad;
        return true;
    }

    /**
     * Recarga la bateria sin pasarse de la capacidad.
     * @param cantidad energia que se quiere recargar, tiene que ser positiva
     * @throws IllegalArgumentException si la cantidad es cero o negativa
     */
    public void recargar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad tiene que ser positiva");
        }
        // miro lo que falta para llenar en vez de sumar, asi no se desborda
        if (cantidad >= energiaMaxima - energia) {
            energia = energiaMaxima;
            return;
        }
        energia = energia + cantidad;
    }

    /**
     * Devuelve la energia que le queda al robot.
     * @return energia actual
     */
    public int getEnergia() {
        return energia;
    }

    /**
     * Compara dos robots por su id.
     * @param otro objeto con el que se compara
     * @return true si es un robot con el mismo id
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        RobotExplorador robot = (RobotExplorador) otro;
        return Objects.equals(id, robot.id);
    }

    /**
     * Calcula el hash con el id, igual que equals.
     * @return codigo hash del robot
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Devuelve el robot en texto con su id y su energia.
     * @return texto con los datos del robot
     */
    @Override
    public String toString() {
        return "RobotExplorador{id=" + id + ", energia=" + energia + ", energiaMaxima=" + energiaMaxima + "}";
    }
}