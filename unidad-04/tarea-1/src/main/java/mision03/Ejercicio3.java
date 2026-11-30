package mision03;

/**
 * Programa de prueba de la misión 3.
 * @author ahdodev
 * @version 1.0.1
 */
public class Ejercicio3 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 03: proyecto preparado");
        Jugador shadow = new Jugador("Shadow");
        shadow.mostrarVida();
        shadow.recibirDanio(30);
        shadow.mostrarVida();
        shadow.recibirDanio(20);
        shadow.mostrarVida();
        shadow.curar(25);
        shadow.mostrarVida();

        try{
            new Jugador (null);
        }catch (IllegalArgumentException e){
            System.out.println("Exepcion esperada : " + e.getMessage());
        }
        try{
            new Jugador ("   ");
        }catch (IllegalArgumentException e){
            System.out.println("Exepcion esperada : " + e.getMessage());
        }
        System.out.println(shadow);
        Jugador otroShadow = new Jugador("Shadow");
        Jugador ghost = new Jugador("Ghost");
        System.out.println("Misma referencia:  " + (shadow == otroShadow));
        System.out.println("Misma identidad: " + shadow.equals(otroShadow));
        System.out.println("Identidad diferente: " + shadow.equals(ghost));
        System.out.println("Compracion con null: " + shadow.equals(null));
        System.out.println("Comparacion con otro tipo: " + shadow.equals("Shadow"));
        System.out.println("Mismo hash: " + (shadow.hashCode() == otroShadow.hashCode()));
    }
}
