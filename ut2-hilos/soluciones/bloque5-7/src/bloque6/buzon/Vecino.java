/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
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
        try {
            for (int i = 1; i <= Cartero.CARTAS; i++) {     // sabe cuántas cartas llegan
                String carta = buzon.recoger();             // si el buzón está vacío, espera aquí
                System.out.println("  Vecino lee " + carta);
                Thread.sleep(100);                          // leerla le lleva 100 ms
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
