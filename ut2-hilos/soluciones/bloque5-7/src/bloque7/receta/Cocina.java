/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.4 – La receta
 *
 * Prepara la receta con un hilo por paso, arrancados en orden inverso.
 */
package bloque7.receta;

import java.util.concurrent.Semaphore;

public class Cocina {

    public static void main(String[] args) throws InterruptedException {
        long inicio = System.currentTimeMillis();
        // Un semáforo por paso que avisa. Empiezan en 0: «todavía no ha terminado».
        Semaphore aguaHervida = new Semaphore(0);
        Semaphore pastaCocida = new Semaphore(0);
        Semaphore verduraPicada = new Semaphore(0);
        Semaphore sofrito = new Semaphore(0);
        Semaphore quesoRallado = new Semaphore(0);
        Semaphore platoListo = new Semaphore(0);

        Semaphore[] nada = {};
        Tarea[] pasos = {       // en el orden de la receta
                new Tarea("hervir agua", 3000, nada, new Semaphore[]{aguaHervida}),
                new Tarea("cocer pasta", 2000, new Semaphore[]{aguaHervida}, new Semaphore[]{pastaCocida}),
                new Tarea("picar verdura", 1000, nada, new Semaphore[]{verduraPicada}),
                new Tarea("sofreír", 1500, new Semaphore[]{verduraPicada}, new Semaphore[]{sofrito}),
                new Tarea("rallar queso", 800, nada, new Semaphore[]{quesoRallado}),
                new Tarea("mezclar", 500, new Semaphore[]{pastaCocida, sofrito, quesoRallado},
                        new Semaphore[]{platoListo}),
        };
        Comensal[] comensales = {new Comensal("Ana", platoListo), new Comensal("Luis", platoListo),
                new Comensal("Marta", platoListo)};

        for (Comensal c : comensales) {
            c.start();                              // los comensales ya están sentados esperando
        }
        for (int i = pasos.length - 1; i >= 0; i--) {
            pasos[i].start();                       // orden inverso: primero «mezclar»
        }
        for (Tarea t : pasos) {
            t.join();
        }
        for (Comensal c : comensales) {
            c.join();
        }
        System.out.println("Receta terminada en " + (System.currentTimeMillis() - inicio) + " ms");
    }
}
