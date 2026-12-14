/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.4 – La cadena de montaje
 *
 * Primer puesto: corta 12 piezas (100 ms cada una) y las deja en la primera bandeja.
 * Al terminar, deja una marca de FIN por cada pintor.
 */
package bloque6.cadena;

public class Cortadora extends Thread {

    public static final int PIEZAS = 12;

    private final Bandeja salida;
    private final int pintores;     // sabe cuántos pintores hay (no cuántas piezas pintarán)

    public Cortadora(Bandeja salida, int pintores) {
        super("Cortadora");
        this.salida = salida;
        this.pintores = pintores;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= PIEZAS; i++) {
                Thread.sleep(100);                  // corta la pieza
                salida.poner("P" + i);
            }
            for (int i = 0; i < pintores; i++) {
                salida.poner(Bandeja.FIN);          // una marca por pintor: cada uno se queda con la suya
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpida");
        }
    }
}
