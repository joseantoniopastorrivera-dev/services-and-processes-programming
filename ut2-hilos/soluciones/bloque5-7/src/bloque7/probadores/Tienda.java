/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.1 – Los probadores
 *
 * 8 clientes y 3 probadores: primero con un semáforo normal y después
 * (ampliación) con uno justo, que reparte los probadores por orden de llegada.
 */
package bloque7.probadores;

import java.util.concurrent.Semaphore;

public class Tienda {

    public static final int PROBADORES = 3;
    public static final int CLIENTES = 8;

    static void abrir(String titulo, boolean porOrden) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        Semaphore probadores = new Semaphore(PROBADORES, porOrden);    // true = justo (FIFO)
        Vigilante vigilante = new Vigilante();
        Cliente[] clientes = new Cliente[CLIENTES];
        for (int i = 0; i < CLIENTES; i++) {
            clientes[i] = new Cliente("Cliente" + (i + 1), probadores, vigilante);
            clientes[i].start();
        }
        for (Cliente c : clientes) {
            c.join();
        }
        System.out.println("Máximo a la vez en los probadores: " + vigilante.getMaximo());
        System.out.println("Permisos libres al final: " + probadores.availablePermits());
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        abrir("Semáforo normal", false);
        abrir("Ampliación: por orden de llegada", true);
    }
}
