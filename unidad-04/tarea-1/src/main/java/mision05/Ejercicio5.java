package mision05;

/**
 * Programa de prueba de la mision 5.
 * @author ahdodev
 * @version 1.0
 */
public class Ejercicio5 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        PerfilJugador perfil = new PerfilJugador("Shadow");
        perfil.mostrarPerfil();
        // sin XP no puede subir
        perfil.subirNivel();
        perfil.ganarExperiencia(40);
        perfil.ganarExperiencia(60);
        perfil.subirNivel();
        perfil.ganarExperiencia(-10);
        perfil.mostrarPerfil();

        try {
            new PerfilJugador(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }
        try {
            new PerfilJugador("");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }

        System.out.println(perfil);

        PerfilJugador otroShadow = new PerfilJugador("Shadow");
        PerfilJugador ghost = new PerfilJugador("Ghost");
        System.out.println("Misma referencia: " + (perfil == otroShadow));
        System.out.println("Misma identidad: " + perfil.equals(otroShadow));
        System.out.println("Identidad diferente: " + perfil.equals(ghost));
        System.out.println("Comparación con null: " + perfil.equals(null));
        System.out.println("Comparación con otro tipo: " + perfil.equals("Shadow"));
        System.out.println("Mismo hash: " + (perfil.hashCode() == otroShadow.hashCode()));
    }
}

