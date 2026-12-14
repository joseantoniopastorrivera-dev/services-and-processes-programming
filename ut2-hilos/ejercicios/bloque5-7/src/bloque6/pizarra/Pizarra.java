/*
 * UT2 · Relación de ejercicios · Ejercicio 6.5 – La pizarra
 *
 * Lectores y escritores: varios alumnos pueden leer a la vez;
 * el profesor, para escribir, necesita la pizarra para él solo.
 */
package bloque6.pizarra;

public class Pizarra {

    // TODO atributos para saber cuántos leen y si alguien escribe
    // (protected, para poder usarlos en PizarraTurnoProfesor)

    protected String texto = "(en blanco)";

    // Para comprobar la solución (ya está hecho)
    protected int maxLectores = 0;
    protected int errores = 0;
    protected int leyendo = 0;
    protected boolean escribiendoAhora = false;

    public synchronized void empezarLeer() throws InterruptedException {
        // TODO
    }

    public synchronized void terminarLeer() {
        // TODO
    }

    public synchronized void empezarEscribir() throws InterruptedException {
        // TODO
    }

    public synchronized void terminarEscribir() {
        // TODO
    }

    // ---- Ya está hecho: leer y escribir el contenido, fuera de synchronized ----

    /** Lee la pizarra; tarda ms milisegundos. */
    public String leer(long ms) throws InterruptedException {
        anotar(1, false);
        try {
            Thread.sleep(ms);
            return texto;
        } finally {
            anotar(-1, false);
        }
    }

    /** Escribe en la pizarra; tarda ms milisegundos. */
    public void escribir(String nuevo, long ms) throws InterruptedException {
        anotar(0, true);
        try {
            texto = nuevo;
            Thread.sleep(ms);
        } finally {
            anotar(0, false);
        }
    }

    /** Comprueba que nunca se lee y se escribe a la vez. */
    private synchronized void anotar(int lector, boolean escribe) {
        leyendo += lector;
        escribiendoAhora = escribe;
        if (leyendo > maxLectores) {
            maxLectores = leyendo;
        }
        if (escribe && leyendo > 0) {
            errores++;
        }
        if (lector > 0 && escribiendoAhora) {
            errores++;
        }
    }

    public synchronized int getMaxLectores() {
        return maxLectores;
    }

    public synchronized int getErrores() {
        return errores;
    }
}
