/*
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * El consumidor: recoge las cartas y tarda 100 ms en leer cada una.
 */
package bloque6.buzon;

public class Vecino extends Thread {

    private final Buzon buzon;

    public Vecino(Buzon buzon) {
        super("Vecino");
        this.buzon = buzon;
    }

    @Override
    public void run() {
        // TODO
    }
}
