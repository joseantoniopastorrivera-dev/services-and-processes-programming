/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e2;

import java.util.concurrent.Semaphore;

/**
 * Ejercicio E2.1 · Estación de ITV, compartida por todos los coches. Usa tres semáforos:
 *
 * - apertura (0 permisos): los coches esperan hasta que el encargado abre. Funciona como un
 *   «torniquete»: cada coche coge el permiso y lo devuelve enseguida, para que pase el siguiente.
 * - lineas (tantos permisos como líneas, justo): como mucho N coches inspeccionándose a la vez;
 *   con fair = true entran por orden de llegada.
 * - mutex (1 permiso): exclusión mutua para los contadores, que leen y cambian varios hilos.
 */
public class Estacion {

    private final int numLineas;
    private final Semaphore apertura = new Semaphore(0);
    private final Semaphore lineas;
    private final Semaphore mutex = new Semaphore(1);

    /** Líneas ocupadas ahora mismo (protegido por mutex). */
    private int ocupadas = 0;

    /** Máximo de líneas ocupadas a la vez durante toda la jornada (protegido por mutex). */
    private int maxOcupadas = 0;

    /** Coches que han pasado la inspección (protegido por mutex). */
    private int atendidos = 0;

    /**
     * @param numLineas líneas de inspección (mayor que 0)
     */
    public Estacion(int numLineas) {
        this.numLineas = numLineas;
        this.lineas = new Semaphore(numLineas, true);
    }

    /** El encargado abre la estación: da el primer permiso del torniquete. */
    public void abrir() {
        System.out.println("El encargado abre la estación");
        apertura.release();
    }

    /**
     * El coche espera a que abran. Coge el permiso y lo devuelve: así pasan todos, uno tras otro,
     * sin tener que saber cuántos coches hay.
     *
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     */
    public void esperarApertura() throws InterruptedException {
        apertura.acquire();
        apertura.release();
    }

    /**
     * El coche ocupa una línea. Si están todas ocupadas, espera a que se libere una.
     *
     * @param coche nombre del coche, para el mensaje
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     */
    public void entrar(String coche) throws InterruptedException {
        lineas.acquire();
        mutex.acquireUninterruptibly();     // sección crítica corta: no merece la pena cortarla a medias
        try {
            ocupadas++;
            maxOcupadas = Math.max(maxOcupadas, ocupadas);
            System.out.printf("%s entra en una línea (ocupadas: %d/%d)%n", coche, ocupadas, numLineas);
        } finally {
            mutex.release();
        }
    }

    /**
     * El coche deja su línea y la estación lo cuenta como atendido.
     *
     * @param coche nombre del coche, para el mensaje
     */
    public void salir(String coche) {
        mutex.acquireUninterruptibly();
        try {
            ocupadas--;
            atendidos++;
            System.out.printf("%s pasa la ITV y sale (ocupadas: %d/%d)%n", coche, ocupadas, numLineas);
        } finally {
            mutex.release();
        }
        lineas.release();                   // fuera del mutex: no hace falta tenerlo para devolver la línea
    }

    /** @return número de líneas de la estación */
    public int getNumLineas() {
        return numLineas;
    }

    /** @return máximo de líneas ocupadas a la vez */
    public int getMaxOcupadas() {
        mutex.acquireUninterruptibly();
        try {
            return maxOcupadas;
        } finally {
            mutex.release();
        }
    }

    /** @return coches atendidos */
    public int getAtendidos() {
        mutex.acquireUninterruptibly();
        try {
            return atendidos;
        } finally {
            mutex.release();
        }
    }
}
