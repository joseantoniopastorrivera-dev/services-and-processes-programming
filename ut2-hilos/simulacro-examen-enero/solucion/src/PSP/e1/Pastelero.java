/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e1;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Ejercicio E1.2 · Pastelero (productor): hace varios pasteles de un tipo y los deja en el mostrador.
 */
public class Pastelero implements Runnable {

    private final String nombre;
    private final String tipo;
    private final int cantidad;
    private final Mostrador mostrador;

    /**
     * @param nombre    nombre del pastelero, por ejemplo "Pastelero 1"
     * @param tipo      tipo de pastel que hace
     * @param cantidad  pasteles que hace en total
     * @param mostrador mostrador compartido
     */
    public Pastelero(String nombre, String tipo, int cantidad, Mostrador mostrador) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.mostrador = mostrador;
    }

    /** Hace cada pastel (entre 200 y 500 ms) y lo coloca. Si le interrumpen, deja de hacer pasteles. */
    @Override
    public void run() {
        try {
            for (int i = 1; i <= cantidad; i++) {
                Thread.sleep(ThreadLocalRandom.current().nextInt(200, 501));
                mostrador.colocar(nombre, tipo);
            }
            System.out.println(nombre + " termina su turno");
        } catch (InterruptedException e) {
            System.out.println(nombre + " interrumpido: deja de hacer pasteles");
        }
    }
}
