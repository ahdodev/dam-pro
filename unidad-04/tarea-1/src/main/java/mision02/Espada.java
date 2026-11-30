package mision02;

import java.util.Objects;

/**
 * Representa una espada del videojuego.
 * @author ahdodev
 * @version 1.0.1
 */
public class Espada {
String nombre;
String material;
int danio;


public Espada(String nombre, String material, int danio){
    if (nombre == null || nombre.isBlank()){
        throw new IllegalArgumentException("El nombre no puede estar vacio");
    }
    if (material == null || material.isBlank()){
        throw new IllegalArgumentException("El material no puede estar vacio");
    }
    if (danio <=0 ){
        throw new IllegalArgumentException("El nombre no puede estar vacio");
    }
    this.nombre = nombre;
    this.material = material;
    this.danio = danio;
}

public void mostrarInformacion(){
    System.out.println(nombre + " | " + material + " | " + danio + " de daño");
}

    @Override
    public boolean equals(Object object) {
        if(this ==object){
            return true;
        }
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Espada diferente = (Espada) object;
        return Objects.equals(nombre,diferente.nombre);
    }
    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
