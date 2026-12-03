package juego.mision04;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Clase para saber si el portal de una incursion ya esta cerrado al llegar.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Portal {
    private Portal() {
    }

    /**
     * Dice si el portal esta cerrado, que es cuando faltan menos de 12 horas para el inicio.
     * Con 12 horas justas sigue abierto.
     * @param llegada momento en que llega el jugador
     * @param inicioIncursion momento en que empieza la incursion
     * @return true si faltan menos de 12 horas y el portal esta cerrado
     * @throws IllegalArgumentException si falta alguna fecha o la llegada es despues del inicio
     */
    public static boolean portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion) {
        if (llegada == null || inicioIncursion == null) {
            throw new IllegalArgumentException("Faltan fechas");
        }
        if (llegada.isAfter(inicioIncursion)) {
            throw new IllegalArgumentException("La llegada no puede ser despues del inicio");
        }
        // tiempo exacto que falta, con nanosegundos
        Duration tiempo = Duration.between(llegada, inicioIncursion);
        if (tiempo.compareTo(Duration.ofHours(12)) < 0) {
            return true;
        }
        return false;
    }

}