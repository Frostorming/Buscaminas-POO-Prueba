package persistencia;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import modelo.Estado_Juego;

// Guarda y carga la partida en un archivo
public class Archivo_Binario implements Archivo {

    // Escribe la partida en el archivo .sav
    @Override
    public void guardar(Estado_Juego estado, String ruta) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta));
        oos.writeObject(estado);
        oos.close();
    }

    // Lee la partida desde el archivo .sav
    @Override
    public Estado_Juego cargar(String ruta) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta));
        Estado_Juego estado = (Estado_Juego) ois.readObject();
        ois.close();
        return estado;
    }
}