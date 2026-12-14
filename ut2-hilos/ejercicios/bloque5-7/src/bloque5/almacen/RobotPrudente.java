/*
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
        // TODO con tryLock(50 ms); si falla, soltar lo que tenga, sumar un reintento,
        //      esperar (al azar, si esperaAlAzar) y volver a intentarlo
    }
}
