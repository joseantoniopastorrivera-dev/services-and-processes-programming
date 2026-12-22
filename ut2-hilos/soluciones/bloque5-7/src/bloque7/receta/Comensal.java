/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.4 – La receta
 *
 * Ampliación: un comensal espera a que el plato esté listo y se sirve.
 */
package bloque7.receta;

import java.util.concurrent.Semaphore;

public class Comensal extends Thread {

    private final Semaphore platoListo;

    public Comensal(String nombre, Semaphore platoListo) {
        super(nombre);
        this.platoListo = platoListo;
    }

    @Override
    public void run() {
        try {
            platoListo.acquire();       // espera el único permiso que suelta «mezclar»...
            System.out.println(Tarea.segundos() + " " + getName() + " se sirve");
            platoListo.release();       // ...y lo devuelve: así se sirve el siguiente (relevo)
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
