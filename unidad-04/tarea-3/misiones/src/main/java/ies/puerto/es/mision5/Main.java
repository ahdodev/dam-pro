package ies.puerto.es.mision5;

/**
 * Programa de prueba de la mision 5 para la contrarreloj.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Main {
    private Main() {

    }

    /**
     * Crea cronometros con los tres constructores, registra vueltas y prueba un caso invalido.
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        CronometroCarrera vacio = new CronometroCarrera();
        CronometroCarrera cronometro = new CronometroCarrera("C-01");
        System.out.println(vacio);
        System.out.println(cronometro);
        cronometro.registrarVuelta(72);
        cronometro.registrarVuelta(68);
        cronometro.registrarVuelta(70);
        // 3 vueltas y el mejor es 68
        System.out.println(cronometro);
        System.out.println("Iguales: " + cronometro.equals(new CronometroCarrera("C-01", 1, 68)));
        try {
            cronometro.registrarVuelta(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println(cronometro);
    }
}