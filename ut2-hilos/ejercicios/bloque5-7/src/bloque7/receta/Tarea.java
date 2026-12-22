/*
 * UT2 · Relación de ejercicios · Ejercicio 7.4 – La receta
 *
 * Un paso de la receta: espera a los pasos de los que depende,
 * trabaja ms milisegundos y avisa a los que dependen de él.
 */
package bloque7.receta;

import java.util.concurrent.Semaphore;

public class Tarea extends Thread {

    private static final long INICIO = System.currentTimeMillis();

    private final long ms;
    private final Semaphore[] espera;
    private final Semaphore[] avisa;

    public Tarea(String nombre, long ms, Semaphore[] espera, Semaphore[] avisa) {
        super(nombre);
        this.ms = ms;
        this.espera = espera;
        this.avisa = avisa;
    }

    @Override
    public void run() {
        // TODO mostrar segundos() + " INICIO " + nombre y segundos() + " FIN    " + nombre
    }

    /** Ya está hecho: segundos desde que arrancó el programa, por ejemplo [ 3,1 s] */
    static String segundos() {
        return String.format("[%4.1f s]", (System.currentTimeMillis() - INICIO) / 1000.0);
    }
}
