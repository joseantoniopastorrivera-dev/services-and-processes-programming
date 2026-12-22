/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.5 – La montaña rusa
 *
 * El vagón tiene CAPACIDAD asientos y solo sale cuando está lleno.
 * Solo se puede subir mientras el vagón carga y bajar cuando ha terminado la vuelta.
 * Solo con semáforos.
 */
package bloque7.atraccion;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Atraccion {

    public static final int CAPACIDAD = 4;

    private final Semaphore puedeSubir = new Semaphore(0);  // asientos libres: el vagón da 4 al cargar
    private final Semaphore lleno = new Semaphore(0);       // aviso: el último en subir avisa al vagón
    private final Semaphore puedeBajar = new Semaphore(0);  // el vagón da 4 al terminar la vuelta
    private final Semaphore vacio = new Semaphore(0);       // aviso: el último en bajar avisa al vagón
    private final Semaphore mutex = new Semaphore(1);       // protege los contadores y la lista

    private int subidos = 0;
    private int bajados = 0;
    private int errores = 0;
    private boolean enMarcha = false;
    private final ArrayList<String> ocupantes = new ArrayList<>();

    // ---------------- Pasajeros ----------------

    /** Espera a poder subir y sube. El último en subir avisa al vagón. */
    public void subir(String pasajero) throws InterruptedException {
        puedeSubir.acquire();               // espera un asiento: solo hay mientras el vagón carga
        mutex.acquire();                    // contar es leer + sumar + comparar: sección crítica
        try {
            if (enMarcha) {
                errores++;                  // no debería pasar nunca
            }
            ocupantes.add(pasajero);
            subidos++;
            System.out.println("  " + pasajero + " sube (" + subidos + "/" + CAPACIDAD + ")");
            if (subidos == CAPACIDAD) {
                lleno.release();            // soy el último: el vagón ya puede salir
            }
        } finally {
            mutex.release();
        }
    }

    /** Espera a que termine la vuelta y baja. El último en bajar avisa al vagón. */
    public void bajar(String pasajero) throws InterruptedException {
        puedeBajar.acquire();               // espera a que el vagón haya dado la vuelta
        mutex.acquire();
        try {
            bajados++;
            System.out.println("  " + pasajero + " baja");
            if (bajados == CAPACIDAD) {
                vacio.release();            // soy el último: el vagón ya puede volver a cargar
            }
        } finally {
            mutex.release();
        }
    }

    // ---------------- Vagón ----------------

    /** Deja subir a CAPACIDAD pasajeros y espera a que el vagón esté lleno. */
    public void cargar() throws InterruptedException {
        mutex.acquire();
        subidos = 0;
        ocupantes.clear();
        mutex.release();
        puedeSubir.release(CAPACIDAD);      // abre 4 asientos, ni uno más
        lleno.acquire();                    // espera el aviso del 4.º pasajero
        mutex.acquire();
        enMarcha = true;
        System.out.println("Sale el vagón con " + ocupantes);
        mutex.release();
    }

    /** Deja bajar a los pasajeros y espera a que el vagón esté vacío. */
    public void descargar() throws InterruptedException {
        mutex.acquire();
        enMarcha = false;
        bajados = 0;
        mutex.release();
        puedeBajar.release(CAPACIDAD);      // los 4 de dentro pueden bajar
        vacio.acquire();                    // no vuelve a cargar hasta que bajan todos
    }

    /** Veces que alguien ha subido con el vagón en marcha (debe ser 0). */
    public int getErrores() throws InterruptedException {
        mutex.acquire();                    // por eso este método lanza InterruptedException
        try {
            return errores;
        } finally {
            mutex.release();
        }
    }
}
