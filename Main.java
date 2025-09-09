import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean seguir = true;
        while (seguir) {
            System.out.println("\n=== JUEGO DE MEMORIA ===");
            System.out.println("1. Nueva partida");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opción: ");
            String op = scanner.nextLine().trim();
            if (op.equals("1")) {
                System.out.print("Ingrese nombre del Jugador 1: ");
                String nombre1 = scanner.nextLine().trim();
                System.out.print("Ingrese nombre del Jugador 2: ");
                String nombre2 = scanner.nextLine().trim();
                int filas = leerEntero(scanner, "Ingrese número de filas: ");
                int columnas = leerEntero(scanner, "Ingrese número de columnas: ");
                try {
                    Juego juego = new Juego(filas, columnas, nombre1, nombre2, scanner);
                    juego.iniciar();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (op.equals("2")) {
                seguir = false;
            } else {
                System.out.println("Opción inválida.");
            }
        }
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.println("Entrada inválida. Ingrese un número.");
            }
        }
    }
}
