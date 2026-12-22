/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e3.dependencias;

/**
 * Ejercicio E3.2 · Un paso de la receta, en su propio hilo. Antes de empezar espera con join() a
 * los pasos previos.
 */
public class Paso extends Thread {

    private static long inicio = System.currentTimeMillis();

    private final int ms;
    private final Thread[] previos;

    /**
     * @param nombre  nombre del paso (será el nombre del hilo)
     * @param ms      lo que tarda, en milisegundos
     * @param previos pasos que tienen que terminar antes (cero, uno o varios)
     */
    public Paso(String nombre, int ms, Thread... previos) {
        super(nombre);
        this.ms = ms;
        this.previos = previos;
    }

    /** Pone el reloj de la receta a cero. */
    public static void marcarInicio() {
        inicio = System.currentTimeMillis();
    }

    /** @return lo que tarda el paso */
    public int getMs() {
        return ms;
    }

    @Override
    public void run() {
        try {
            for (Thread previo : previos) {
                previo.join();              // espera a CADA paso previo
            }
            System.out.printf("[%4d ms] Empieza: %s%n", System.currentTimeMillis() - inicio, getName());
            Thread.sleep(ms);
            System.out.printf("[%4d ms] Termina: %s%n", System.currentTimeMillis() - inicio, getName());
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido: la receta no se completa");
        }
    }
}
