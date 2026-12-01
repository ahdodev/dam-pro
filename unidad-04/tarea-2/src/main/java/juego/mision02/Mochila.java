package juego.mision02;

public final class Mochila {
    private Mochila() {
    }

    public static int[] moverMaldicionesAlFondo(int[] mochila) {
        if (mochila == null) {
            throw new IllegalArgumentException();
        }
        if (mochila.length == 0) {
            return new int[0];
        }
        int posicion = 0;
        int[] mochilaOrdenada = new int[mochila.length];
        for(int valor:mochila) {
            if (valor >= 0) {
                mochilaOrdenada[posicion] = valor;
                posicion++;
            }
        }
        for (int i = 0; i < mochila.length || posicion < mochila.length; i++) {
            int valor = mochila[i];
            if (valor<0) {
                mochilaOrdenada[posicion] = valor;
                posicion++;
            }

        }


        return mochilaOrdenada;

    }

}