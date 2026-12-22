/*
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
        // TODO apuntar el hilo en hilosUsados, tardar 100-300 ms y devolver (examen * 7) % 11
        //      (si es el examen ILEGIBLE, lanzar IllegalStateException)
        return 0;
    }
}
