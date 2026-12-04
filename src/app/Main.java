package app;

import controlador.Control_Juego;
import persistencia.Archivo_Binario;
import vista.Vista_Consola;

// Aqui empieza todo el programa
public class Main {
    public static void main(String[] args) {
        Vista_Consola vista = new Vista_Consola();
        Archivo_Binario archivo = new Archivo_Binario();
        Control_Juego controlador = new Control_Juego(vista, archivo);
        controlador.iniciarJuego();
    }
}