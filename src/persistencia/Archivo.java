package persistencia;

import java.io.IOException;
import modelo.Estado_Juego;

// Define las acciones para guardar y cargar
public interface Archivo {
    void guardar(Estado_Juego estado, String ruta) throws IOException;
    Estado_Juego cargar(String ruta) throws IOException, ClassNotFoundException;
}