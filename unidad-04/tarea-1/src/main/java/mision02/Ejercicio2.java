package mision02;

/**
 * Programa de prueba de la misión 2.
 * @author ahdodev
 * @version 1.0.1
 */
public class Ejercicio2 {
    /**
     * Punto de entrada del programa.
     */
    public static void main(String[] args) {
        System.out.println("Misión 02: proyecto preparado");
         Espada basica = new Espada ("Espada basica","Madera",10);
        Espada guerrera = new Espada ("Espada guerrera","Hierro",25);
        Espada legendaria = new Espada ("Espada legendaria","Madera",50);
        basica.mostrarInformacion();
        guerrera.mostrarInformacion();
        legendaria.mostrarInformacion();

        try {
            new Espada ("", "Hierro",10);
        }catch (IllegalArgumentException e) {
            System.out.println("Exepcion esperada: " + e.getMessage());
        }
        try {
            new Espada ("Espada rota", null,10);
        }catch (IllegalArgumentException e) {
            System.out.println("Exepcion esperada: " + e.getMessage());
        }
        try {
            new Espada ("Espada rota", "Hierro",0);
        }catch (IllegalArgumentException e) {
            System.out.println("Exepcion esperada: " + e.getMessage());
        }
        System.out.println(basica);

        Espada otraBasica = new Espada("Espada basica", "Piedra",5);
        System.out.println("Misma referencia:  " + (basica == otraBasica));
        System.out.println("Misma identidad: " + basica.equals(otraBasica));
        System.out.println("Identidad diferente: " + basica.equals(guerrera));
        System.out.println("Compracion con null: " + basica.equals(null));
        System.out.println("Comparacion con otro tipo: " + basica.equals("Espada basica"));
        System.out.println("Mismo hash: " + (basica.hashCode() == otraBasica.hashCode()));


    }
}
