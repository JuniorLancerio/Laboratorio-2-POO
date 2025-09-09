import java.util.Scanner;

public class Juego {
    private Tablero tablero;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugadorActual;
    private Scanner scanner;

    public Juego(int filas, int columnas, String nombre1, String nombre2, Scanner scanner) {
        this.tablero = new Tablero(filas, columnas);
        this.jugador1 = new Jugador(nombre1);
        this.jugador2 = new Jugador(nombre2);
        this.jugadorActual = jugador1;
        this.scanner = scanner;
    }

    public void iniciar() {
        while (tablero.quedanFichas()) {
            System.out.println("\n=========================");
            System.out.println("Turno de: " + jugadorActual.getNombre());
            tablero.mostrarTablero();

            int f1 = leerEntero("Ingrese fila de la primera ficha: ") - 1;
            int c1 = leerEntero("Ingrese columna de la primera ficha: ") - 1;
            int f2 = leerEntero("Ingrese fila de la segunda ficha: ") - 1;
            int c2 = leerEntero("Ingrese columna de la segunda ficha: ") - 1;

            if (!coordenadaValida(f1, c1) || !coordenadaValida(f2, c2)) {
                System.out.println("Coordenadas fuera de rango.");
                continue;
            }
            if (f1 == f2 && c1 == c2) {
                System.out.println("Debe escoger dos fichas distintas.");
                continue;
            }
            Ficha ficha1 = tablero.getFicha(f1, c1);
            Ficha ficha2 = tablero.getFicha(f2, c2);
            if (ficha1.estaEmparejada() || ficha2.estaEmparejada()) {
                System.out.println("Alguna de las fichas ya está emparejada.");
                continue;
            }

            ficha1.setVisible(true);
            ficha2.setVisible(true);
            tablero.mostrarTablero();

            boolean pareja = ficha1.getSimbolo().equals(ficha2.getSimbolo());
            if (pareja) {
                ficha1.setEmparejada(true);
                ficha2.setEmparejada(true);
                jugadorActual.aumentarPuntaje();
                System.out.println("¡Pareja encontrada! Juegas de nuevo.");
            } else {
                System.out.println("No son iguales. Presione Enter para continuar...");
                scanner.nextLine();
                scanner.nextLine();
                ficha1.setVisible(false);
                ficha2.setVisible(false);
                cambiarTurno();
            }
        }
        mostrarResultados();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String s = scanner.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.println("Entrada inválida. Ingrese un número.");
            }
        }
    }

    private boolean coordenadaValida(int f, int c) {
        return f >= 0 && f < tablero.getFilas() && c >= 0 && c < tablero.getColumnas();
    }

    private void cambiarTurno() {
        jugadorActual = (jugadorActual == jugador1) ? jugador2 : jugador1;
    }

    private void mostrarResultados() {
        System.out.println("\n=== RESULTADOS ===");
        tablero.mostrarTablero();
        System.out.println(jugador1.getNombre() + ": " + jugador1.getPuntaje());
        System.out.println(jugador2.getNombre() + ": " + jugador2.getPuntaje());
        if (jugador1.getPuntaje() > jugador2.getPuntaje()) {
            System.out.println("Ganador: " + jugador1.getNombre());
        } else if (jugador2.getPuntaje() > jugador1.getPuntaje()) {
            System.out.println("Ganador: " + jugador2.getNombre());
        } else {
            System.out.println("¡Empate!");
        }
    }
}
