package modelo;

// Casilla que tiene una bomba
public class Casilla_Mina extends Casilla {
    private static final long serialVersionUID = 1L;

    public Casilla_Mina(int fila, int columna) {
        super(fila, columna);
    }

    // Si es mina
    @Override
    public boolean esMina() {
        return true;
    }

    // Muestra X si exploto, P si tiene marca o - si sigue tapada
    @Override
    public char obtenerSimboloVisible() {
        if (isDescubierta()) {
            return 'X';
        } else if (isMarcada()) {
            return 'P';
        } else {
            return '-';
        }
    }
}