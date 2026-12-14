/*
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * El productor: deja CARTAS cartas en el buzón, una cada 50 ms.
 */
package bloque6.buzon;

public class Cartero extends Thread {

    public static final int CARTAS = 10;

    private final Buzon buzon;

    public Cartero(Buzon buzon) {
        super("Cartero");
        this.buzon = buzon;
    }

    @Override
    public void run() {
        // TODO
    }
}
