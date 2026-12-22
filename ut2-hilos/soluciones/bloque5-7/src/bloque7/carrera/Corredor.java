/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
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
        try {
            salida.await();                         // en la línea de salida hasta que el juez dé la señal
            long inicio = System.currentTimeMillis();
            Thread.sleep(msCarrera);                // corre
            long tiempo = System.currentTimeMillis() - inicio;
            clasificacion.llegar(getName(), tiempo);
            System.out.println("  " + getName() + " llega a la meta");
            llegada.countDown();                    // uno menos por llegar
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
