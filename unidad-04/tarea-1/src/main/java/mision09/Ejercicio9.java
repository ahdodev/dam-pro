package mision09;

/**
 * Programa de prueba de la mision 9.
 * @author ahdodev
 */
public class Ejercicio9 {
    public static void main(String[] args) {
        Montura alpha = new Montura("Alpha", 60);
        System.out.println(alpha);
        System.out.println(alpha.viajar());
        System.out.println(alpha.viajar());
        System.out.println(alpha.viajar());
        System.out.println(alpha);

        Montura otraAlpha = new Montura("Alpha", 100);
        Montura beta = new Montura("Beta", 40);
        System.out.println("Misma referencia: " + (alpha == otraAlpha));
        System.out.println("Iguales: " + alpha.equals(otraAlpha));
        System.out.println("Distintos: " + alpha.equals(beta));
        System.out.println("Null: " + alpha.equals(null));
        System.out.println("Otra clase: " + alpha.equals("Alpha"));
        System.out.println("Mismo hash: " + (alpha.hashCode() == otraAlpha.hashCode()));

        try {
            new Montura("Alpha", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Montura("   ", 50);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

