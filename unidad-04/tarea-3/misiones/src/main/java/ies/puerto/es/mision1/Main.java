package ies.puerto.es.mision1;

/**
 * Programa de prueba de la mision 1 para probar el kart.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Main {
    private Main() {

    }

    /**
     * Crea karts con los tres constructores, acelera y prueba un caso invalido.
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        Kart vacio = new Kart();
        Kart kart = new Kart("K-01");
        Kart completo = new Kart("K-01", "Cometa", 35, 100);
        System.out.println(vacio);
        System.out.println(kart);
        // acelerar 90 con maxima 80 se queda en 80
        kart.acelerar(90);
        System.out.println(kart);
        System.out.println("Iguales: " + kart.equals(completo));
        try {
            kart.acelerar(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println(kart);
    }
}