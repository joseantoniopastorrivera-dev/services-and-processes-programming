/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.6 – La corrección de exámenes
 *
 * La tarea de corregir UN examen: devuelve la nota.
 * El examen ILEGIBLE no se puede corregir: lanza una excepción.
 */
package bloque7.examenes;

import java.util.Set;
import java.util.concurrent.Callable;

public class Correccion implements Callable<Integer> {

    public static final int ILEGIBLE = 13;

    private final int examen;
    private final Set<String> hilosUsados;

    public Correccion(int examen, Set<String> hilosUsados) {
        this.examen = examen;
        this.hilosUsados = hilosUsados;
    }

    @Override
    public Integer call() throws InterruptedException {
        hilosUsados.add(Thread.currentThread().getName());  // pool-1-thread-3...: el conjunto es sincronizado
        Thread.sleep(100 + (int) (Math.random() * 200));    // corregir: 100-300 ms
        if (examen == ILEGIBLE) {
            throw new IllegalStateException("el examen " + examen + " está ilegible");
        }
        return (examen * 7) % 11;                           // nota de 0 a 10, comprobable
    }
}
