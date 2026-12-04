package modelo;

// Casilla normal sin bomba
public class Casilla_Segura extends Casilla {
    private static final long serialVersionUID = 1L;

    // Cuantas minas hay pegadas a esta casilla
    private int minasAdyacentes;

    public Casilla_Segura(int fila, int columna) {
        super(fila, columna);
        this.minasAdyacentes = 0;
    }

    // No es mina
    @Override
    public boolean esMina() {
        return false;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }

    // Muestra - o P si esta tapada; si ya se abrio muestra V o el numero
    @Override
    public char obtenerSimboloVisible() {
        if (!isDescubierta()) {
            if (isMarcada()) {
                return 'P';
            } else {
                return '-';
            }
        }
        if (minasAdyacentes == 0) {
            return 'V';
        } else {
            return (char) ('0' + minasAdyacentes);
        }
    }
}