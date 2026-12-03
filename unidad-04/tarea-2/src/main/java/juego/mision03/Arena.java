package juego.mision03;

/**
 * Clase para contar los rivales del tablon que estan dentro de un rango de nivel.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Arena {
    private Arena() {
    }

    /**
     * Cuenta los niveles del tablon que estan entre el minimo y el maximo, ambos incluidos.
     * Los niveles van separados por comas y pueden llevar signo y espacios.
     * @param niveles texto con los niveles separados por comas
     * @param nivelMinimo nivel mas bajo que se acepta
     * @param nivelMaximo nivel mas alto que se acepta
     * @return cuantos rivales estan dentro del rango
     * @throws IllegalArgumentException si el tablon es null o esta vacio, alguna ficha esta vacia
     *     o no es un int valido, o el minimo es mayor que el maximo
     */
    public static int contarRivalesEnRango(String niveles, int nivelMinimo, int nivelMaximo) {
        // programacion defensiva: compruebo los casos raros antes de nada
        if (niveles == null || niveles.isBlank()) {
            throw new IllegalArgumentException("El tablon no puede estar vacio");
        }
        if (nivelMinimo > nivelMaximo) {
            throw new IllegalArgumentException("El minimo no puede ser mayor que el maximo");
        }
        // le pongo una coma al final para que el ultimo nivel tambien se cuente
        String tablon = niveles + ",";
        String nivelActual = "";
        int resultado = 0;
        for (int i = 0; i < tablon.length(); i++) {
            char letra = tablon.charAt(i);
            // al llegar a una coma ya tengo un nivel entero
            if (letra == ',') {
                // si no hay nada entre comas, error
                if (nivelActual.isEmpty()) {
                    throw new IllegalArgumentException("Hay una ficha vacia");
                }
                // si no es un int valido parseInt ya da error
                int nivel = Integer.parseInt(nivelActual);
                if (nivel >= nivelMinimo && nivel <= nivelMaximo) {
                    resultado++;
                }
                nivelActual = "";
            }
            // si no es coma ni espacio lo voy juntando
            if (letra != ',' && letra != ' ') {
                nivelActual += letra;
            }
        }
        return resultado;
    }

}