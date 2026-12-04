package modelo;

import java.io.Serializable;

// Clase base para cada cuadrito del tablero
public abstract class Casilla implements Serializable, Interfaz {
    private static final long serialVersionUID = 1L;

    // Datos de cada casilla
    private int fila;
    private int columna;
    private boolean descubierta;
    private boolean marcada;

    // Al empezar, la casilla esta tapada y sin marca
    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.descubierta = false;
        this.marcada = false;
    }

    // Cada tipo de casilla dice si es mina o no
    public abstract boolean esMina();

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void setMarcada(boolean marcada) {
        this.marcada = marcada;
    }
}