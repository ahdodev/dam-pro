package juego.mision05;

/**
 * Partida de prueba de la mision 5 para reclutar familiares.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Partida {
    private Partida() {
    }

    /**
     * Recluta a Luna, muestra su ficha y la compara con otra Luna.
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        Familiar luna = new Familiar("Luna", "cuervo");
        luna.mostrarFicha();
        // mismo nombre aunque sea otra especie
        Familiar otraLuna = new Familiar("Luna", "zorro");
        System.out.println("Iguales: " + luna.equals(otraLuna));
    }
}