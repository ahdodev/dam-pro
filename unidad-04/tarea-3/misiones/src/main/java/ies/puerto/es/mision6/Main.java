package ies.puerto.es.mision6;

/**
 * Programa de prueba de la mision 6 para la barra de vida.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Main {
    private Main() {

    }

    /**
     * Crea personajes con los tres constructores, quita y da vida y prueba un caso invalido.
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        Personaje vacio = new Personaje();
        Personaje personaje = new Personaje("P-01");
        System.out.println(vacio);
        System.out.println(personaje);
        personaje.recibirDanio(30);
        System.out.println(personaje);
        // se cura 50 pero no pasa de 100
        System.out.println(personaje.curar(50));
        System.out.println(personaje);
        personaje.recibirDanio(150);
        System.out.println(personaje);
        // a 0 ya no se puede curar
        System.out.println(personaje.curar(10));
        System.out.println("Iguales: " + personaje.equals(new Personaje("P-01", "Luna", 70, 100)));
        try {
            new Personaje("P-02", "Luna", -1, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}