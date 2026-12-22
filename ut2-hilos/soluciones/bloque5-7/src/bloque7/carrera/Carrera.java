/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.7 – La carrera
 *
 * 6 corredores salen a la vez; el juez espera a que lleguen todos, pero
 * cierra la meta a los 4 s.
 */
package bloque7.carrera;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class Carrera {

    public static void main(String[] args) throws InterruptedException {
        String[] nombres = {"Ana", "Bruno", "Carla", "Dani", "Eva", "Fran"};
        CountDownLatch salida = new CountDownLatch(1);              // una sola señal: la del juez
        CountDownLatch llegada = new CountDownLatch(nombres.length); // una cuenta por corredor
        Clasificacion clasificacion = new Clasificacion();

        for (String nombre : nombres) {
            int ms = nombre.equals("Fran") ? 6000 : 1500 + (int) (Math.random() * 2000);  // Fran, lesionado
            new Corredor(nombre, ms, salida, llegada, clasificacion).start();
        }
        Thread.sleep(500);                          // se colocan en la línea de salida
        System.out.println("Juez: ¡YA!");
        salida.countDown();                         // 1 → 0: salen todos a la vez

        boolean todos = llegada.await(4, TimeUnit.SECONDS);    // espera, pero como mucho 4 s
        if (todos) {
            System.out.println("Juez: han llegado todos");
        } else {
            System.out.println("Juez: meta cerrada. Faltan " + llegada.getCount() + " corredor(es)");
        }
        System.out.println("Clasificación:");
        clasificacion.mostrar();
    }
}
