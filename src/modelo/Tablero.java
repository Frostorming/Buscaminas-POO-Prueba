package modelo;

import java.io.Serializable;
import java.util.Random;
import excepciones.Casilla_Descubierta;

// Aqui esta toda la logica del tablero de 10x10
public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int FILAS = 10;
    public static final int COLUMNAS = 10;
    public static final int TOTAL_MINAS = 10;

    private Casilla[][] casillas;

    public Tablero() {
        this.casillas = new Casilla[FILAS][COLUMNAS];
        inicializarTablero();
    }

    // Llena el tablero vacio, luego pone las minas y calcula los numeros
    public void inicializarTablero() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                casillas[f][c] = new Casilla_Segura(f, c);
            }
        }
        colocarMinasAleatorias();
        calcularAdyacencias();
    }

    // Pone 10 minas en lugares al azar
    private void colocarMinasAleatorias() {
        Random random = new Random();
        int colocadas = 0;
        while (colocadas < TOTAL_MINAS) {
            int f = random.nextInt(FILAS);
            int c = random.nextInt(COLUMNAS);
            if (!casillas[f][c].esMina()) {
                casillas[f][c] = new Casilla_Mina(f, c);
                colocadas = colocadas + 1;
            }
        }
    }

    // Le pone a cada casilla segura cuantas minas tiene cerca
    private void calcularAdyacencias() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (!casillas[f][c].esMina()) {
                    int cantidad = contarMinasAlrededor(f, c);
                    Casilla_Segura segura = (Casilla_Segura) casillas[f][c];
                    segura.setMinasAdyacentes(cantidad);
                }
            }
        }
    }

    // Cuenta las minas en los 8 cuadritos de alrededor
    private int contarMinasAlrededor(int fila, int col) {
        int conteo = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = col + dc;
                if (esCoordenadaValida(nf, nc) && casillas[nf][nc].esMina()) {
                    conteo = conteo + 1;
                }
            }
        }
        return conteo;
    }

    // Revisa que la fila y columna no se salgan del 10x10
    private boolean esCoordenadaValida(int fila, int col) {
        return fila >= 0 && fila < FILAS && col >= 0 && col < COLUMNAS;
    }

    // Abre una casilla; devuelve true si piso una mina
    public boolean descubrirCasilla(int fila, int col) throws Casilla_Descubierta {
        Casilla casilla = casillas[fila][col];
        if (casilla.isDescubierta()) {
            throw new Casilla_Descubierta("La casilla ya fue descubierta.");
        }

        casilla.setMarcada(false);
        casilla.setDescubierta(true);

        if (casilla.esMina()) {
            return true;
        }

        Casilla_Segura segura = (Casilla_Segura) casilla;
        if (segura.getMinasAdyacentes() == 0) {
            descubrirAdyacentesEnCascada(fila, col);
        }
        return false;
    }

    // Si esta vacia, abre tambien las de alrededor que esten vacias
    private void descubrirAdyacentesEnCascada(int fila, int col) {
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = col + dc;
                if (esCoordenadaValida(nf, nc)) {
                    Casilla vecina = casillas[nf][nc];
                    if (!vecina.isDescubierta() && !vecina.esMina() && !vecina.isMarcada()) {
                        vecina.setDescubierta(true);
                        Casilla_Segura vecinaSegura = (Casilla_Segura) vecina;
                        if (vecinaSegura.getMinasAdyacentes() == 0) {
                            descubrirAdyacentesEnCascada(nf, nc);
                        }
                    }
                }
            }
        }
    }

    // Pone o quita la marca P
    public void marcarCasilla(int fila, int col) {
        Casilla casilla = casillas[fila][col];
        if (!casilla.isDescubierta()) {
            casilla.setMarcada(!casilla.isMarcada());
        }
    }

    // Revisa si ya se abrieron todas las casillas sin mina
    public boolean verificarVictoria() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (!casillas[f][c].esMina() && !casillas[f][c].isDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }

    // Muestra todas las minas cuando el jugador pierde
    public void revelarTodasLasMinas() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (casillas[f][c].esMina()) {
                    casillas[f][c].setDescubierta(true);
                }
            }
        }
    }

    public Casilla getCasilla(int fila, int col) {
        return casillas[fila][col];
    }
}