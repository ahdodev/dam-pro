package juego.mision01;

/**
 * Clase relacionada con el botin
 * @author ahdodev
 * @version 1.0.0
 */
public final class Botin {

    /**
     * Constructor por defecto de la clase
     */
    private Botin() {
    }

    /**
     * Funcion que realiza la suma del botin de elite
     * @param valoresBotin int array de los valores del botin
     * @param umbralRareza int umbral de rareza
     * @return long con la suma de los valores
     * @throws IllegalArgumentException
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if (valoresBotin == null  ){
            throw new IllegalArgumentException("El inventario no puede ser vacio.");
        }
        if (valoresBotin.length == 0){
            return 0;
        }
        long suma = 0;
        for (int valores : valoresBotin){
            if (valores > umbralRareza){
                suma += valores;
            }
        }
        return suma;

    }


}
