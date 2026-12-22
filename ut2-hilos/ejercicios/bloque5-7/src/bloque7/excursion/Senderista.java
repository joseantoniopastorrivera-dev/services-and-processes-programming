/*
 * UT2 · Relación de ejercicios · Ejercicio 7.8 – La excursión
 *
 * Hace ETAPAS etapas (0,5-1,5 s cada una) y en cada refugio espera a los demás.
 * Ampliación: si abandona > 0, se retira en esa etapa.
 */
package bloque7.excursion;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Senderista extends Thread {

    public static final int ETAPAS = 3;

    private final CyclicBarrier refugio;
    private final int abandona;

    public Senderista(String nombre, CyclicBarrier refugio, int abandona) {
        super(nombre);
        this.refugio = refugio;
        this.abandona = abandona;
    }

    @Override
    public void run() {
        // TODO
    }
}
