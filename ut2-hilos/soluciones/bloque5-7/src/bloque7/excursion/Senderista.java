/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.8 – La excursión
 *
 * Hace ETAPAS etapas (0,5-1,5 s cada una) y en cada refugio espera a los demás.
 * Ampliación: si abandona > 0, se retira en esa etapa; los demás esperan como mucho
 * ESPERA_MAXIMA ms y, si no llega, se suspende la excursión.
 */
package bloque7.excursion;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Senderista extends Thread {

    public static final int ETAPAS = 3;
    public static final long ESPERA_MAXIMA = 3000;

    private final CyclicBarrier refugio;
    private final int abandona;

    public Senderista(String nombre, CyclicBarrier refugio, int abandona) {
        super(nombre);
        this.refugio = refugio;
        this.abandona = abandona;
    }

    @Override
    public void run() {
        try {
            for (int etapa = 1; etapa <= ETAPAS; etapa++) {
                Thread.sleep(500 + (int) (Math.random() * 1000));  // camina a su ritmo: 0,5-1,5 s
                if (etapa == abandona) {
                    System.out.println(getName() + " se retira en la etapa " + etapa);
                    return;                                         // no llega al refugio
                }
                System.out.println(getName() + " llega al refugio de la etapa " + etapa);
                refugio.await(ESPERA_MAXIMA, TimeUnit.MILLISECONDS); // espera a los demás; la barrera se reinicia sola
            }
        } catch (TimeoutException e) {
            System.out.println(getName() + " se cansa de esperar: se suspende la excursión");    // el que agota el tiempo
        } catch (BrokenBarrierException e) {
            System.out.println(getName() + " ve la barrera rota: se suspende la excursión");     // los demás que esperaban
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
