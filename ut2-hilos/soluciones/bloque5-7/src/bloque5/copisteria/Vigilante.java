/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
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
        ThreadMXBean jvm = ManagementFactory.getThreadMXBean();   // la JVM sabe qué cerrojo tiene y espera cada hilo
        try {
            while (true) {
                Thread.sleep(1000);                               // revisa una vez por segundo
                long[] bloqueados = jvm.findDeadlockedThreads();  // null si no hay ningún ciclo de esperas
                if (bloqueados != null) {
                    System.out.println("¡INTERBLOQUEO! Hilos bloqueados: " + bloqueados.length);
                    for (ThreadInfo hilo : jvm.getThreadInfo(bloqueados)) {
                        System.out.println("  " + hilo.getThreadName() + " (" + hilo.getThreadState()
                                + ") espera " + recursoDe(hilo) + ", que tiene " + hilo.getLockOwnerName());
                    }
                    System.out.println("Nadie soltará nada: hay que parar el programa.");
                    return;                                       // el vigilante ha hecho su trabajo
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Vigilante interrumpido");
        }
    }

    /** Traduce el cerrojo que espera el hilo a un recurso de la copistería (compara la identidad del objeto). */
    private String recursoDe(ThreadInfo hilo) {
        for (Recurso r : recursos) {
            if (hilo.getLockInfo() != null
                    && hilo.getLockInfo().getIdentityHashCode() == System.identityHashCode(r)) {
                return r.getNombre();
            }
        }
        return hilo.getLockName();                                // un cerrojo que no es de la copistería
    }
}
