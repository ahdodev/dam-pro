package ies.puerto.es.mision2;

/**
 * Programa de prueba de la mision 2 para mover avatares.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Main {
    private Main() {

    }

    /**
     * Crea avatares con los tres constructores, los mueve y prueba un caso invalido.
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        Avatar vacio = new Avatar();
        Avatar avatar = new Avatar("A-01");
        Avatar rival = new Avatar("A-02", "Rival", 2, 1);
        System.out.println(vacio);
        System.out.println(avatar);
        System.out.println("Misma casilla: " + avatar.comparteCasillaCon(rival));
        avatar.mover(2, 1);
        System.out.println(avatar);
        // misma casilla pero distinto id
        System.out.println("Misma casilla: " + avatar.comparteCasillaCon(rival));
        System.out.println("Iguales: " + avatar.equals(rival));
        System.out.println("Iguales: " + avatar.equals(new Avatar("A-01", "Luna", 0, 0)));
        try {
            new Avatar("A-03", " ", 0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}