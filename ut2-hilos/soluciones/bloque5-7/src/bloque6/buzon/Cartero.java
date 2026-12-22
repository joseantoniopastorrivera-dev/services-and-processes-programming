/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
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
        try {
            for (int i = 1; i <= CARTAS; i++) {
                Thread.sleep(50);                   // reparte una carta cada 50 ms
                buzon.dejar("Carta " + i);          // si el buzón está lleno, espera aquí
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
