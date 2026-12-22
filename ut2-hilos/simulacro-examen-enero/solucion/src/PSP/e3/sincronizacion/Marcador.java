/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e3.sincronizacion;

/**
 * Ejercicio E3.1 · Marcador de entradas del estadio, compartido por todas las puertas.
 *
 * Lleva dos cuentas de las mismas entradas: una protegida con synchronized y otra sin proteger,
 * para ver la condición de carrera. total++ NO es atómico: son tres pasos (leer, sumar, escribir),
 * y si dos hilos leen el mismo valor a la vez, una de las dos sumas se pierde.
 */
public class Marcador {

    private int seguro = 0;
    private int inseguro = 0;

    /** Suma una entrada en exclusión mutua: solo un hilo a la vez ejecuta el método. */
    public synchronized void sumarSeguro() {
        seguro++;
    }

    /** Suma una entrada SIN sincronizar (a propósito, para comparar). */
    public void sumarInseguro() {
        inseguro++;
    }

    /** @return entradas contadas con sincronización */
    public synchronized int getSeguro() {
        return seguro;
    }

    /** @return entradas contadas sin sincronización (el main lo lee cuando ya han terminado las puertas) */
    public int getInseguro() {
        return inseguro;
    }
}
