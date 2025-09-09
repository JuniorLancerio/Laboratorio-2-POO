import java.util.ArrayList;
import java.util.Collections;

public class Tablero {
    private Ficha[][] fichas;
    private int filas;
    private int columnas;

    public Tablero(int filas, int columnas) {
        if ((filas * columnas) % 2 != 0) throw new IllegalArgumentException("El tablero debe tener número par de casillas.");
        this.filas = filas;
        this.columnas = columnas;
        this.fichas = new Ficha[filas][columnas];
        inicializarFichas();
    }

    private void inicializarFichas() {
        String[] base = {"(._.)","('-')","(o_o)","(^_^)","(>_<)","(¬_¬)","(°_°)","(T_T)"};
        int total = filas * columnas;
        int parejas = total / 2;
        ArrayList<String> simbolos = new ArrayList<>();
        for (int i = 0; i < parejas; i++) {
            String s = base[i % base.length];
            simbolos.add(s);
            simbolos.add(s);
        }
        Collections.shuffle(simbolos);
        int k = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                fichas[i][j] = new Ficha(simbolos.get(k++));
            }
        }
    }

    public void mostrarTablero() {
        System.out.println("\nTablero:");
        System.out.print("   ");
        for (int j = 0; j < columnas; j++) System.out.printf("%2d ", j + 1);
        System.out.println();
        for (int i = 0; i < filas; i++) {
            System.out.printf("%2d ", i + 1);
            for (int j = 0; j < columnas; j++) {
                Ficha f = fichas[i][j];
                if (f.estaEmparejada() || f.estaVisible()) {
                    System.out.print(f.getSimbolo() + " ");
                } else {
                    System.out.print(" X ");
                }
            }
            System.out.println();
        }
    }

    public Ficha getFicha(int fila, int columna) {
        return fichas[fila][columna];
    }

    public boolean quedanFichas() {
        for (int i = 0; i < filas; i++)
            for (int j = 0; j < columnas; j++)
                if (!fichas[i][j].estaEmparejada()) return true;
        return false;
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
}
