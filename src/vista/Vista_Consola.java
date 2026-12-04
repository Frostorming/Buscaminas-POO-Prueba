package vista;

import java.util.Scanner;
import modelo.Tablero;

// Muestra el tablero y los textos en la consola
public class Vista_Consola {
    private Scanner scanner;

    public Vista_Consola() {
        this.scanner = new Scanner(System.in);
    }

    // Dibuja el tablero con letras A-J y numeros 1-10
    public void mostrarTablero(Tablero tablero) {
        System.out.println("\n    1  2  3  4  5  6  7  8  9  10");
        System.out.println("  +------------------------------+");
        for (int f = 0; f < Tablero.FILAS; f++) {
            char letraFila = (char) ('A' + f);
            System.out.print(letraFila + " | ");
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                System.out.print(tablero.getCasilla(f, c).obtenerSimboloVisible() + "  ");
            }
            System.out.println("|");
        }
        System.out.println("  +------------------------------+");
        System.out.println("Leyenda: [-] Cubierta | [V] Vacia | [1-8] Minas cerca | [P] Marcada | [X] Mina");
    }

    // Muestra las opciones del menu
    public void mostrarMenu() {
        System.out.println("\n--- OPCIONES ---");
        System.out.println("1. Descubrir casilla (ej. A5)");
        System.out.println("2. Marcar / Desmarcar posible mina");
        System.out.println("3. Guardar partida");
        System.out.println("4. Cargar partida");
        System.out.println("5. Salir");
        System.out.print("Elige una opcion: ");
    }

    // Lee el numero que elige el usuario
    public int leerOpcion() {
        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    // Lee lo que escribe el jugador y lo pasa a mayusculas
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim().toUpperCase();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    // Limpia la entrada si hubo un error al escribir
    public void limpiarBuffer() {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }
}