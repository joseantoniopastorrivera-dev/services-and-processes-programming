/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 5.2 – El almacén robotizado
 *
 * Robot que no se queda esperando con una estantería cogida (tryLock).
 */
package bloque5.almacen;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class RobotPrudente extends Robot {

    private final boolean esperaAlAzar;

    public RobotPrudente(String nombre, Estanteria origen, Estanteria destino, boolean esperaAlAzar) {
        super(nombre, origen, destino);
        this.esperaAlAzar = esperaAlAzar;
    }

    @Override
    protected void mover() throws InterruptedException {
        ReentrantLock a = origen.getCerrojo();
        ReentrantLock b = destino.getCerrojo();
        while (true) {
            if (a.tryLock(50, TimeUnit.MILLISECONDS)) {          // espera como mucho 50 ms la primera
                try {
                    Thread.sleep(20);                            // coge la caja
                    if (b.tryLock(50, TimeUnit.MILLISECONDS)) {  // y como mucho 50 ms la segunda
                        try {
                            Thread.sleep(20);                    // la deja
                            return;                              // movimiento hecho (los finally sueltan b y a)
                        } finally {
                            b.unlock();
                        }
                    }
                } finally {
                    a.unlock();                                  // sin la segunda, SUELTA la primera
                }
            }
            reintentos++;                                        // no lo ha conseguido: otro intento
            if (esperaAlAzar) {
                Thread.sleep((long) (Math.random() * 51));       // 0-50 ms al azar: así no reintentan a la vez
            }
        }
    }
}
