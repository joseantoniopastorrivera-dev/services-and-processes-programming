/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e3.dependencias;

/**
 * Ejercicio E3.2 · Caso de DEPENDENCIAS: la tortilla de patatas.
 *
 *   pelar (800) ──> freír (1000) ──┐
 *                                  ├──> mezclar (300) ──> cuajar (600)
 *   batir (400) ───────────────────┘
 *
 * Camino crítico: pelar + freír + mezclar + cuajar = 2700 ms. En secuencial: 3100 ms.
 */
public class Receta {

    public static void main(String[] args) throws InterruptedException {
        Paso pelar = new Paso("Pelar las patatas", 800);
        Paso batir = new Paso("Batir los huevos", 400);
        Paso freir = new Paso("Freír las patatas", 1000, pelar);
        Paso mezclar = new Paso("Mezclar patatas y huevo", 300, freir, batir);
        Paso cuajar = new Paso("Cuajar la tortilla", 600, mezclar);
        Paso[] pasos = {pelar, batir, freir, mezclar, cuajar};

        Paso.marcarInicio();
        for (Paso p : pasos) {
            p.start();                      // en orden de dependencias: join() nunca ve un hilo sin arrancar
        }
        cuajar.join();                      // si ha terminado el último, han terminado todos

        int secuencial = 0;
        for (Paso p : pasos) {
            secuencial += p.getMs();
        }
        System.out.println("Tortilla lista. En secuencial serían " + secuencial + " ms");
    }
}
