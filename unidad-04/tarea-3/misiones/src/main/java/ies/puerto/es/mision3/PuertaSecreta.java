package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una puerta secreta que solo se abre con su codigo de cuatro digitos.
 * @author ahdodev
 * @version 1.0.0
 */
public final class PuertaSecreta {
    private final String id;
    private final String codigo;
    private boolean abierta;

    /**
     * Crea una puerta cerrada con un id aleatorio y el codigo 0000.
     */
    public PuertaSecreta() {
        id = UUID.randomUUID().toString();
        codigo = "0000";
        abierta = false;
    }

    /**
     * Crea una puerta cerrada con el id que le paso y el codigo 0000.
     * @param id identificador de la puerta
     * @throws IllegalArgumentException si el id es null o esta en blanco
     */
    public PuertaSecreta(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        this.id = id;
        codigo = "0000";
        abierta = false;
    }

    /**
     * Crea una puerta cerrada con su propio codigo.
     * @param id identificador de la puerta
     * @param codigo codigo de cuatro digitos
     * @throws IllegalArgumentException si el id esta vacio o el codigo no tiene cuatro digitos
     */
    public PuertaSecreta(String id, String codigo) {
        this(id, codigo, false);
    }

    /**
     * Crea una puerta con todos sus datos comprobando que el codigo sea valido.
     * @param id identificador de la puerta
     * @param codigo codigo de cuatro digitos
     * @param abierta si la puerta empieza abierta o no
     * @throws IllegalArgumentException si el id esta vacio o el codigo no tiene cuatro digitos
     */
    public PuertaSecreta(String id, String codigo, boolean abierta) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (codigo == null || codigo.length() != 4) {
            throw new IllegalArgumentException("El codigo tiene que tener cuatro digitos");
        }
        // miro que todos sean numeros
        for (int i = 0; i < codigo.length(); i++) {
            char letra = codigo.charAt(i);
            if (letra < '0' || letra > '9') {
                throw new IllegalArgumentException("El codigo solo puede tener numeros");
            }
        }
        this.id = id;
        this.codigo = codigo;
        this.abierta = abierta;
    }

    /**
     * Intenta abrir la puerta con un codigo.
     * @param intento codigo que se prueba
     * @return true si el codigo es el correcto y la puerta se abre, false si no coincide
     * @throws IllegalArgumentException si el intento es null
     */
    public boolean intentarAbrir(String intento) {
        if (intento == null) {
            throw new IllegalArgumentException("El intento no puede ser null");
        }
        // si falla no cambio nada
        if (!codigo.equals(intento)) {
            return false;
        }
        abierta = true;
        return true;
    }

    /**
     * Cierra la puerta.
     */
    public void cerrar() {
        abierta = false;
    }

    /**
     * Dice si la puerta esta abierta.
     * @return true si esta abierta, false si esta cerrada
     */
    public boolean estaAbierta() {
        return abierta;
    }

    /**
     * Compara dos puertas por su id.
     * @param otro objeto con el que se compara
     * @return true si es una puerta con el mismo id
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        PuertaSecreta puerta = (PuertaSecreta) otro;
        return Objects.equals(id, puerta.id);
    }

    /**
     * Calcula el hash con el id, igual que equals.
     * @return codigo hash de la puerta
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Devuelve la puerta en texto con su id y si esta abierta, sin enseniar el codigo.
     * @return texto con los datos de la puerta
     */
    @Override
    public String toString() {
        return "PuertaSecreta{id=" + id + ", abierta=" + abierta + "}";
    }
}