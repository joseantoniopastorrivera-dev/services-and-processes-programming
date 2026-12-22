/*
 * UT2 · Relación de ejercicios · Ejercicio 7.8 – La excursión
 *
 * 4 senderistas, 3 etapas y una CyclicBarrier de 4 con una acción de recuento.
 * Después, la ampliación: Leo se retira en la etapa 2.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.excursion;

import java.util.concurrent.CyclicBarrier;

public class Excursion {

    static void caminar(String titulo, int etapaAbandonoLeo) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        long inicio = System.currentTimeMillis();
        String[] nombres = {"Ana", "Leo", "Marta", "Óscar"};
        CyclicBarrier refugio = new CyclicBarrier(nombres.length, new Recuento());
        Senderista[] grupo = new Senderista[nombres.length];
        for (int i = 0; i < nombres.length; i++) {
            int abandona = 0;
            if (nombres[i].equals("Leo")) {
                abandona = etapaAbandonoLeo;
            }
            grupo[i] = new Senderista(nombres[i], refugio, abandona);
            grupo[i].start();
        }
        for (Senderista s : grupo) {
            s.join();
        }
        System.out.println("Fin de la excursión: " + (System.currentTimeMillis() - inicio) + " ms");
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        caminar("Todos llegan", 0);
        caminar("Leo se retira en la etapa 2", 2);
    }
}
