package mision08;

public class Ejercicio8 {
    public static void main(String[] args) {
        Cofre alpha = new Cofre("Alpha", 50);
        System.out.println(alpha);
        System.out.println(alpha.abrir());
        System.out.println(alpha.abrir());
        System.out.println(alpha);

        Cofre otroAlpha = new Cofre("Alpha", 10);
        Cofre beta = new Cofre("Beta", 20);
        System.out.println("Misma referencia: " + (alpha == otroAlpha));
        System.out.println("Iguales: " + alpha.equals(otroAlpha));
        System.out.println("Distintos: " + alpha.equals(beta));
        System.out.println("Null: " + alpha.equals(null));
        System.out.println("Otra clase: " + alpha.equals("Alpha"));
        System.out.println("Mismo hash: " + (alpha.hashCode() == otroAlpha.hashCode()));

        try {
            new Cofre("Alpha", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Cofre("   ", 50);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

