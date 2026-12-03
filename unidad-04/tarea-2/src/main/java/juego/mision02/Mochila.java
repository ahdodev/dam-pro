package juego.mision02;

/**
 * Clase para ordenar la mochila dejando los objetos malditos al fondo.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Mochila {
    private Mochila() {
    }

    /**
     * Devuelve una mochila nueva con los negativos (malditos) al final.
     * Cada grupo mantiene su orden y la mochila original no cambia.
     * @param mochila objetos de la mochila, los negativos son malditos
     * @return array nuevo con los malditos al fondo
     * @throws IllegalArgumentException si la mochila es null
     */
    public static int[] moverMaldicionesAlFondo(int[] mochila) {
        // programacion defensiva: compruebo los casos raros antes de nada
        if (mochila == null) {
            throw new IllegalArgumentException("La mochila no puede ser null");
        }
        // si esta vacia devuelvo una nueva vacia, no la misma
        if (mochila.length == 0) {
            return new int[0];
        }
        int[] resultado = new int[mochila.length];
        int posicion = 0;
        // primero los normales y los huecos, en su orden
        for (int objeto : mochila) {
            if (objeto >= 0) {
                resultado[posicion] = objeto;
                posicion++;
            }
        }
        // y detras los malditos, tambien en su orden
        for (int objeto : mochila) {
            if (objeto < 0) {
                resultado[posicion] = objeto;
                posicion++;
            }
        }
        return resultado;
    }

}