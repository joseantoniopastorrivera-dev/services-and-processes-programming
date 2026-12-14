/*
 * UT2 · Relación de ejercicios · Ejercicio 7.5 – La montaña rusa
 *
 * El vagón tiene CAPACIDAD asientos y solo sale cuando está lleno.
 * Solo se puede subir mientras el vagón carga y bajar cuando ha terminado la vuelta.
 */
package bloque7.atraccion;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Atraccion {

    public static final int CAPACIDAD = 4;

    // TODO semáforos y atributos

    // ---------------- Pasajeros ----------------

    /** Espera a poder subir y sube. El último en subir avisa al vagón. */
    public void subir(String pasajero) throws InterruptedException {
        // TODO
    }

    /** Espera a que termine la vuelta y baja. El último en bajar avisa al vagón. */
    public void bajar(String pasajero) throws InterruptedException {
        // TODO
    }

    // ---------------- Vagón ----------------

    /** Deja subir a CAPACIDAD pasajeros y espera a que el vagón esté lleno. */
    public void cargar() throws InterruptedException {
        // TODO mostrar "Sale el vagón con " + la lista de ocupantes
    }

    /** Deja bajar a los pasajeros y espera a que el vagón esté vacío. */
    public void descargar() throws InterruptedException {
        // TODO
    }

    /** Veces que alguien ha subido con el vagón en marcha (debe ser 0). */
    public int getErrores() throws InterruptedException {
        // TODO
        return 0;
    }
}
