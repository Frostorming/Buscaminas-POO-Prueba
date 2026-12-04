package excepciones;

// Error propio para cuando el jugador intenta abrir una casilla que ya abrio antes
public class Casilla_Descubierta extends Exception {
    private static final long serialVersionUID = 1L;

    public Casilla_Descubierta(String mensaje) {
        super(mensaje);
    }
}