package mision06;

/**
 * Programa de prueba de la misión 6.
 * @author Alumno
 * @version 1.0
 */
public class Ejercicio6 {
    /**
     * Punto de entrada del programa.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Pocion alpha = new Pocion("Alpha", 3);
        System.out.println(alpha);
        System.out.println(alpha.beber());
        System.out.println(alpha.beber());
        System.out.println(alpha.beber());
        System.out.println(alpha.beber());
        System.out.println(alpha);

        Pocion otraAlpha = new Pocion("Alpha", 3);
        Pocion beta = new Pocion("Beta", 2);
        System.out.println("Misma referencia: " + (alpha == otraAlpha));
        System.out.println("Misma identidad: " + alpha.equals(otraAlpha));
        System.out.println("Identidad diferente: " + alpha.equals(beta));
        System.out.println("Comparación con null: " + alpha.equals(null));
        System.out.println("Comparación con otro tipo: " + alpha.equals("Alpha"));
        System.out.println("Mismo hash: " + (alpha.hashCode() == otraAlpha.hashCode()));

        try {
            new Pocion("Alpha", 6);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            new Pocion("   ", 3);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
