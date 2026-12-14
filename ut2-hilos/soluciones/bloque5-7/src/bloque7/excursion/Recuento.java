/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.8 – La excursión
 *
 * Acción de la barrera: se ejecuta cada vez que están todos en el refugio.
 */
package bloque7.excursion;

public class Recuento implements Runnable {

    private int etapa = 0;      // sin synchronized: la barrera la ejecuta un solo hilo cada vez

    @Override
    public void run() {
        etapa++;
        System.out.println("== Todos en el refugio: etapa " + etapa + " terminada ==");
    }
}
