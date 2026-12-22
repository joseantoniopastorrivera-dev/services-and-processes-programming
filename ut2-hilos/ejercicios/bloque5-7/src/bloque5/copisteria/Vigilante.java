/*
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Ampliación: detecta el interbloqueo desde el propio programa (ThreadMXBean).
 */
package bloque5.copisteria;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;

public class Vigilante extends Thread {

    private final Recurso[] recursos;

    public Vigilante(Recurso[] recursos) {
        super("Vigilante");
        this.recursos = recursos;
    }

    @Override
    public void run() {
        // TODO ampliación: cada segundo, findDeadlockedThreads(); si hay interbloqueo, explicarlo y terminar
    }
}
