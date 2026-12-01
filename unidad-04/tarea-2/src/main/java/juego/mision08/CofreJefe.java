package juego.mision08;

public class CofreJefe {

    private final String runa;
    private int recompensa;
    private boolean  abierto;

    public CofreJefe(String runa, int recompensa) {
        if (runa == null || runa.isBlank()) {
            throw new IllegalArgumentException("La runa no puede ser vacia");
        }
        if (recompensa <= 0){
            throw new IllegalArgumentException("La recompensa tiene que ser positiva");
        }
        this.runa = runa;
        this.recompensa = recompensa;
        this.abierto = false;
    }

    public int abrir() {
      if (abierto){
          return 0;
      }
      abierto = true;
      return recompensa;
    }

    @Override
    public String toString() {
        return runa + " | recompensa: " + recompensa + " | abierto: " + abierto;
    }
}
