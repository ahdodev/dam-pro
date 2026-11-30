package mision07;

/**
 * Programa de prueba de la mision 7.
 * @author ahdodev
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Armadura alpha = new Armadura("Alpha", 80);
        System.out.println(alpha);
        System.out.println(alpha.recibirGolpe());
        System.out.println(alpha.recibirGolpe());
        System.out.println(alpha);

        Armadura otraAlpha = new Armadura("Alpha", 100);
        Armadura beta = new Armadura("Beta", 50);
        System.out.println("Misma referencia: " + (alpha == otraAlpha));
        System.out.println("Iguales: " + alpha.equals(otraAlpha));
        System.out.println("Distintos: " + alpha.equals(beta));
        System.out.println("Null: " + alpha.equals(null));
        System.out.println("Otra clase: " + alpha.equals("Alpha"));
        System.out.println("Mismo hash: " + (alpha.hashCode() == otraAlpha.hashCode()));

        try {
            new Armadura("Alpha", 101);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Armadura("   ", 50);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

