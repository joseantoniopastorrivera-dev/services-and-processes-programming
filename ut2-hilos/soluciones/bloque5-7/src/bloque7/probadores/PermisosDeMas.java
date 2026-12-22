/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.1 – Los probadores · pregunta 3 (mal a propósito)
 *
 * Un acquire() y dos release() sobre un Semaphore(3).
 */
package bloque7.probadores;

import java.util.concurrent.Semaphore;

public class PermisosDeMas {

    public static void main(String[] args) throws InterruptedException {
        Semaphore probadores = new Semaphore(3);
        probadores.acquire();       // 3 → 2
        probadores.release();       // 2 → 3
        probadores.release();       // 3 → 4: Semaphore no comprueba quién devuelve ni cuántos había
        System.out.println("Permisos: " + probadores.availablePermits());
    }
}
