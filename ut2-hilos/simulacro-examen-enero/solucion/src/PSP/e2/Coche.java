/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e2;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Ejercicio E2.2 · Un coche que pasa la ITV: espera a que abran, ocupa una línea, se inspecciona
 * (entre 500 y 1500 ms) y la deja libre.
 */
public class Coche implements Runnable {

    private final String nombre;
    private final Estacion estacion;

    /**
     * @param nombre   nombre del coche, por ejemplo "Coche 4"
     * @param estacion estación compartida
     */
    public Coche(String nombre, Estacion estacion) {
        this.nombre = nombre;
        this.estacion = estacion;
    }

    @Override
    public void run() {
        try {
            System.out.println(nombre + " llega a la ITV");
            estacion.esperarApertura();
            estacion.entrar(nombre);
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1501));   // la inspección
            } finally {
                estacion.salir(nombre);      // finally: la línea se devuelve SIEMPRE, también si le interrumpen
            }
        } catch (InterruptedException e) {
            System.out.println(nombre + " interrumpido: se va sin pasar la ITV");
        }
    }
}
