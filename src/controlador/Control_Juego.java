package controlador;

import java.io.IOException;
import java.util.InputMismatchException;
import excepciones.Casilla_Descubierta;
import modelo.Estado_Juego;
import modelo.Jugador;
import modelo.Tablero;
import persistencia.Archivo;
import vista.Vista_Consola;

// Controla todo el juego y une la vista con el tablero
public class Control_Juego {
    private static final String ARCHIVO_GUARDADO = "partida_buscaminas.sav";

    private Tablero tablero;
    private Jugador jugador;
    private Vista_Consola vista;
    private Archivo archivo;

    public Control_Juego(Vista_Consola vista, Archivo archivo) {
        this.vista = vista;
        this.archivo = archivo;
        this.tablero = new Tablero();
    }

    // Ciclo que mantiene el juego corriendo hasta ganar, perder o salir
    public void iniciarJuego() {
        String nombre = vista.leerTexto("Ingresa tu nombre de jugador: ");
        if (nombre.isEmpty()) {
            nombre = "Jugador";
        }
        this.jugador = new Jugador(nombre);

        boolean jugando = true;
        while (jugando) {
            vista.mostrarTablero(tablero);
            vista.mostrarMenu();
            try {
                int opcion = vista.leerOpcion();
                switch (opcion) {
                    case 1:
                        jugando = procesarDescubrir();
                        break;
                    case 2:
                        procesarMarcar();
                        break;
                    case 3:
                        guardar();
                        break;
                    case 4:
                        cargar();
                        break;
                    case 5:
                        vista.mostrarMensaje("Saliendo del juego. Hasta luego!");
                        jugando = false;
                        break;
                    default:
                        vista.mostrarMensaje("Opcion invalida. Elige entre 1 y 5.");
                        break;
                }
            } catch (InputMismatchException e) {
                vista.mostrarMensaje("Error: debes ingresar un numero valido.");
                vista.limpiarBuffer();
            }
        }
    }

    // Pide la coordenada, la abre y revisa si gano o perdio
    private boolean procesarDescubrir() {
        try {
            int[] coords = pedirCoordenadas();
            boolean pisoMina = tablero.descubrirCasilla(coords[0], coords[1]);
            jugador.incrementarMovimientos();

            if (pisoMina) {
                tablero.revelarTodasLasMinas();
                vista.mostrarTablero(tablero);
                vista.mostrarMensaje("BOOM! Pisaste una mina. Fin del juego, " + jugador.getNombre());
                return false;
            }
            if (tablero.verificarVictoria()) {
                vista.mostrarTablero(tablero);
                vista.mostrarMensaje("FELICIDADES " + jugador.getNombre() + "! Ganaste en "
                        + jugador.getMovimientos() + " movimientos.");
                return false;
            }
        } catch (Casilla_Descubierta e) {
            vista.mostrarMensaje("Aviso: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            vista.mostrarMensaje("Error: coordenada fuera del tablero (usa A-J y 1-10).");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje("Error: formato invalido. Usa por ejemplo A5.");
        }
        return true;
    }

    // Pide la coordenada para marcar o desmarcar una casilla
    private void procesarMarcar() {
        try {
            int[] coords = pedirCoordenadas();
            tablero.marcarCasilla(coords[0], coords[1]);
        } catch (ArrayIndexOutOfBoundsException e) {
            vista.mostrarMensaje("Error: coordenada fuera del tablero (usa A-J y 1-10).");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje("Error: formato invalido. Usa por ejemplo A5.");
        }
    }

    // Cambia algo como "A5" a numeros de fila y columna
    private int[] pedirCoordenadas() {
        String entrada = vista.leerTexto("Ingresa coordenada (ej. A5): ");
        if (entrada.length() < 2) {
            throw new IllegalArgumentException();
        }
        int fila = entrada.charAt(0) - 'A';
        int col = Integer.parseInt(entrada.substring(1)) - 1;
        return new int[] { fila, col };
    }

    // Llama al archivo para guardar la partida
    private void guardar() {
        try {
            Estado_Juego estado = new Estado_Juego(tablero, jugador);
            archivo.guardar(estado, ARCHIVO_GUARDADO);
            vista.mostrarMensaje("Partida guardada en " + ARCHIVO_GUARDADO);
        } catch (IOException e) {
            vista.mostrarMensaje("No se pudo guardar la partida.");
        }
    }

    // Llama al archivo para cargar la partida
    private void cargar() {
        try {
            Estado_Juego estado = archivo.cargar(ARCHIVO_GUARDADO);
            this.tablero = estado.getTablero();
            this.jugador = estado.getJugador();
            vista.mostrarMensaje("Partida cargada. Bienvenido de nuevo, " + jugador.getNombre());
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarMensaje("No se encontro una partida guardada.");
        }
    }
}