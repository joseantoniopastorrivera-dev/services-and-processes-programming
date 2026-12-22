/*
 * UT2 · Relación de ejercicios · Ejercicio 5.2 – El almacén robotizado
 *
 * Cada robot pasa MOVIMIENTOS cajas de la estantería «origen» a la «destino».
 * Para cada movimiento necesita las dos estanterías a la vez.
 * Los tres robots forman un círculo: R1 va de A a B, R2 de B a C y R3 de C a A.
 * Esta versión coge las estanterías con lock().
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque5.almacen;

import java.util.concurrent.locks.ReentrantLock;

public class Robot extends Thread {

    public static final int MOVIMIENTOS = 10;

    protected final Estanteria origen;
    protected final Estanteria destino;
    protected int hechos = 0;
    protected int reintentos = 0;

    public Robot(String nombre, Estanteria origen, Estanteria destino) {
        super(nombre);
        this.origen = origen;
        this.destino = destino;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < MOVIMIENTOS; i++) {
                mover();
                hechos++;
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }

    /** Coge las dos estanterías con lock(), mueve una caja y las suelta. */
    protected void mover() throws InterruptedException {
        ReentrantLock a = origen.getCerrojo();
        ReentrantLock b = destino.getCerrojo();
        a.lock();
        try {
            Thread.sleep(20);           // coge la caja
            b.lock();
            try {
                Thread.sleep(20);       // la deja
            } finally {
                b.unlock();
            }
        } finally {
            a.unlock();
        }
    }

    public int getHechos() {
        return hechos;
    }

    public int getReintentos() {
        return reintentos;
    }
}
