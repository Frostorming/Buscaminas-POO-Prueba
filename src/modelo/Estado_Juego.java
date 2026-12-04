package modelo;

import java.io.Serializable;

// Junta el tablero y el jugador para guardarlos juntos en el archivo
public class Estado_Juego implements Serializable {
    private static final long serialVersionUID = 1L;

    private Tablero tablero;
    private Jugador jugador;

    public Estado_Juego(Tablero tablero, Jugador jugador) {
        this.tablero = tablero;
        this.jugador = jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }
}