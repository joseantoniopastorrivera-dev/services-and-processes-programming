/*
 * UT2 · Relación de ejercicios · Ejercicio 7.2 – La impresora
 *
 * Una impresora que solo puede imprimir un documento cada vez.
 */
package bloque7.impresora;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Impresora {

    public static final int LINEAS = 4;

    // TODO atributos

    /** Imprime el documento; si la impresora está ocupada, espera lo que haga falta. */
    public void imprimir(String oficinista, int documento) throws InterruptedException {
        // TODO
    }

    /**
     * Ampliación: espera como mucho msPaciencia. Devuelve false si no ha podido
     * imprimir porque se ha cansado de esperar.
     */
    public boolean imprimirSiPuedo(String oficinista, int documento, long msPaciencia) throws InterruptedException {
        // TODO
        return false;
    }

    /** Ya está hecho: imprime las líneas del documento (50 ms cada una). */
    protected void imprimirLineas(String oficinista, int documento) throws InterruptedException {
        for (int i = 1; i <= LINEAS; i++) {
            System.out.println("    " + oficinista + " · documento " + documento + " · línea " + i);
            Thread.sleep(50);
        }
    }
}
