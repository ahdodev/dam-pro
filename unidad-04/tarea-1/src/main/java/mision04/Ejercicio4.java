package mision04;

/**
 * Programa de prueba de la mision 4.
 * @author ahdodev
 * @version 1.0.1
 */
public class Ejercicio4 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        Monedero monedero = new Monedero("Shadow");
        System.out.println("Inicial: " + monedero.getMonedas());
        monedero.ganarMonedas(50);
        System.out.println("Tras ganar: " + monedero.getMonedas());
        monedero.gastarMonedas(80);
        System.out.println("Tras comprar: " + monedero.getMonedas());
        // estas dos no tienen que cambiar nada
        monedero.gastarMonedas(200);
        monedero.ganarMonedas(-50);
        System.out.println("Final: " + monedero.getMonedas());

        try {
            new Monedero(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }
        try {
            new Monedero("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }

        System.out.println(monedero);

        Monedero otroShadow = new Monedero("Shadow");
        Monedero ghost = new Monedero("Ghost");
        System.out.println("Misma referencia: " + (monedero == otroShadow));
        System.out.println("Misma identidad: " + monedero.equals(otroShadow));
        System.out.println("Identidad diferente: " + monedero.equals(ghost));
        System.out.println("Comparación con null: " + monedero.equals(null));
        System.out.println("Comparación con otro tipo: " + monedero.equals("Shadow"));
        System.out.println("Mismo hash: " + (monedero.hashCode() == otroShadow.hashCode()));
    }
}

