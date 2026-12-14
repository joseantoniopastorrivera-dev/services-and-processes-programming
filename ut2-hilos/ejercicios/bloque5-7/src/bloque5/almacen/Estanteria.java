/*
 * UT2 · Relación de ejercicios · Ejercicio 5.2 – El almacén robotizado
 *
 * Una estantería del almacén. Solo un robot puede usarla a la vez: tiene un
 * cerrojo explícito (ReentrantLock), que permite intentar cogerlo sin quedarse
 * esperando para siempre (tryLock).
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque5.almacen;

import java.util.concurrent.locks.ReentrantLock;

public class Estanteria {

    private final String nombre;
    private final ReentrantLock cerrojo = new ReentrantLock();

    public Estanteria(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public ReentrantLock getCerrojo() {
        return cerrojo;
    }
}
