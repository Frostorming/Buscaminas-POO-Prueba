package modelo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import excepciones.Casilla_Descubierta;

// Pruebas para ver que el tablero funcione bien
public class Tablero_Test {

    private Tablero tablero;

    // Crea un tablero limpio antes de cada prueba
    @BeforeEach
    void setUp() {
        tablero = new Tablero();
    }

    // Revisa que haya 10 minas
    @Test
    void testDimensionesYCantidadDeMinas() {
        int minasContadas = 0;
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (tablero.getCasilla(f, c).esMina()) {
                    minasContadas = minasContadas + 1;
                }
            }
        }
        assertEquals(10, minasContadas);
    }

    // Revisa que salga error si se abre la misma casilla dos veces
    @Test
    void testCasillaYaDescubiertaLanzaExcepcion() throws Casilla_Descubierta {
        int filaSegura = 0;
        int colSegura = 0;
        boolean encontrada = false;

        for (int f = 0; f < Tablero.FILAS && !encontrada; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (!tablero.getCasilla(f, c).esMina()) {
                    filaSegura = f;
                    colSegura = c;
                    encontrada = true;
                    break;
                }
            }
        }

        tablero.descubrirCasilla(filaSegura, colSegura);
        int fFinal = filaSegura;
        int cFinal = colSegura;
        assertThrows(Casilla_Descubierta.class, () -> {
            tablero.descubrirCasilla(fFinal, cFinal);
        });
    }

    // Revisa que funcione marcar y desmarcar con P
    @Test
    void testMarcarYDesmarcarCasilla() {
        tablero.marcarCasilla(0, 0);
        assertTrue(tablero.getCasilla(0, 0).isMarcada());

        tablero.marcarCasilla(0, 0);
        assertFalse(tablero.getCasilla(0, 0).isMarcada());
    }

    // Revisa que salga error si se pone una coordenada fuera del tablero
    @Test
    void testCoordenadaFueraDeRangoLanzaExcepcion() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            tablero.descubrirCasilla(15, 15);
        });
    }
}