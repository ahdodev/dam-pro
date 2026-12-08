package ies.puerto.es.mision4;

/**
 * Programa de prueba de la mision 4 para gastar y recargar la bateria.
 * @author ahdodev
 * @version 1.0.0
 */
public final class Main {
    private Main() {

    }

    /**
     * Crea robots con los tres constructores, gasta y recarga energia y prueba un caso invalido.
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        RobotExplorador vacio = new RobotExplorador();
        RobotExplorador robot = new RobotExplorador("R-01");
        System.out.println(vacio);
        System.out.println(robot);
        System.out.println(robot.consumirEnergia(7));
        System.out.println(robot);
        // le quedan 3, no le llega para 4
        System.out.println(robot.consumirEnergia(4));
        robot.recargar(9);
        System.out.println(robot);
        System.out.println("Iguales: " + robot.equals(new RobotExplorador("R-01", 3, 10)));
        try {
            new RobotExplorador("R-02", 11, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}