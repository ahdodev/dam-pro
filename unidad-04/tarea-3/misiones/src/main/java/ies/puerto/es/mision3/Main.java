package ies.puerto.es.mision3;

/**
 * Programa de prueba de la mision 3 para abrir la puerta secreta.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Main {
    private Main() {

    }

    /**
     * Crea puertas con los tres constructores, prueba codigos y un caso invalido.
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        PuertaSecreta vacia = new PuertaSecreta();
        PuertaSecreta puerta = new PuertaSecreta("P-01", "0427", false);
        System.out.println(vacia);
        System.out.println(puerta);
        // codigo mal, sigue cerrada
        System.out.println(puerta.intentarAbrir("9999"));
        System.out.println(puerta.intentarAbrir("0427"));
        System.out.println(puerta);
        puerta.cerrar();
        System.out.println(puerta);
        System.out.println("Iguales: " + puerta.equals(new PuertaSecreta("P-01")));
        try {
            new PuertaSecreta("P-02", "427", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}