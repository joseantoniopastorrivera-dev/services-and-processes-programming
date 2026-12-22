/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.7 – La carrera
 *
 * La clasificación: la escriben todos los corredores a la vez, cada uno al llegar.
 */
package bloque7.carrera;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Clasificacion {

    private final AtomicInteger puestos = new AtomicInteger(0);                 // último puesto repartido
    private final ConcurrentLinkedQueue<String> llegadas = new ConcurrentLinkedQueue<>(); // segura sin cerrojos

    /** Apunta al corredor en el siguiente puesto, con su tiempo. */
    public void llegar(String corredor, long ms) {
        int puesto = puestos.incrementAndGet();     // atómico: dos corredores nunca reciben el mismo puesto
        llegadas.add(String.format("%d.º %-6s %.2f s", puesto, corredor, ms / 1000.0));
    }

    /**
     * Muestra la clasificación por orden de apunte. Pedir el puesto y añadir a la cola son dos
     * pasos atómicos distintos: si dos corredores se apuntan en el mismo instante, «3.º» podría
     * salir antes que «2.º». Los puestos son únicos, pero se reparten al apuntarse, no por el tiempo.
     */
    public void mostrar() {
        for (String linea : llegadas) {             // el iterador de la cola no falla aunque alguien añada
            System.out.println("  " + linea);
        }
    }
}
