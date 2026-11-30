package mision06;

import java.util.Objects;

/**
 * Representa una poción del videojuego.
 * @author ahdodev
 * @version 1.0.1
 */
public class Pocion {

    private final String nombre;

    private  int dosis;

    public Pocion(String nombre, int dosis){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre no valido");
        }
        if (dosis < 1 || dosis > 5){
            throw new IllegalArgumentException("Dosis no valida");
        }
        this.nombre = nombre;
                this.dosis = dosis;
}

public int beber (){
        if (dosis == 0){
            return 0;
        }
        dosis--;
        return 25;
}

    @Override
    public String toString() {
        return  nombre + " | dosis: " + dosis;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object){
            return true;
        }
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Pocion diferente = (Pocion) object;
        return Objects.equals(nombre, diferente.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
