package modelo;

import java.io.Serializable;

// Guarda el nombre y los intentos del jugador
public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int movimientos;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.movimientos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getMovimientos() {
        return movimientos;
    }

    // Suma 1 movimiento cada vez que juega
    public void incrementarMovimientos() {
        this.movimientos = this.movimientos + 1;
    }
}