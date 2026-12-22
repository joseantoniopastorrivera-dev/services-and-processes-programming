/*
 * UT2 · Relación de ejercicios · Ejercicio 7.7 – La carrera
 *
 * Espera la señal de salida, corre msCarrera milisegundos y se apunta al llegar.
 */
package bloque7.carrera;

import java.util.concurrent.CountDownLatch;

public class Corredor extends Thread {

    private final CountDownLatch salida;
    private final CountDownLatch llegada;
    private final Clasificacion clasificacion;
    private final int msCarrera;

    public Corredor(String nombre, int msCarrera, CountDownLatch salida, CountDownLatch llegada,
                    Clasificacion clasificacion) {
        super(nombre);
        this.msCarrera = msCarrera;
        this.salida = salida;
        this.llegada = llegada;
        this.clasificacion = clasificacion;
    }

    @Override
    public void run() {
        // TODO
    }
}
