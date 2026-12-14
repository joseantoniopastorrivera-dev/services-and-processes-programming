/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.6 – La corrección de exámenes
 *
 * Corrige EXAMENES exámenes con grupos de hilos de distinto tamaño.
 */
package bloque7.examenes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Corrector {

    public static final int EXAMENES = 40;

    static void corregir(int profesores) throws InterruptedException {
        long inicio = System.currentTimeMillis();
        Set<String> hilos = Collections.synchronizedSet(new HashSet<>());   // lo escriben varios hilos a la vez
        ExecutorService grupo = Executors.newFixedThreadPool(profesores);   // N hilos que se reutilizan
        List<Future<Integer>> notas = new ArrayList<>();
        for (int examen = 1; examen <= EXAMENES; examen++) {
            notas.add(grupo.submit(new Correccion(examen, hilos)));         // no espera: devuelve un Future
        }
        grupo.shutdown();           // no admite más tareas; los hilos acaban al terminar las que tiene
        resumir(profesores + " profesor(es), submit()", notas, hilos, inicio);
    }

    /** Ampliación: invokeAll() manda todas las tareas y espera a que terminen todas. */
    static void corregirConInvokeAll(int profesores) throws InterruptedException {
        long inicio = System.currentTimeMillis();
        Set<String> hilos = Collections.synchronizedSet(new HashSet<>());
        List<Correccion> tareas = new ArrayList<>();
        for (int examen = 1; examen <= EXAMENES; examen++) {
            tareas.add(new Correccion(examen, hilos));
        }
        ExecutorService grupo = Executors.newFixedThreadPool(profesores);
        List<Future<Integer>> notas = grupo.invokeAll(tareas);  // bloquea hasta que están TODAS hechas
        grupo.shutdown();
        resumir(profesores + " profesor(es), invokeAll()", notas, hilos, inicio);
    }

    /** Recoge las notas de los Future y muestra el resumen. */
    private static void resumir(String titulo, List<Future<Integer>> notas, Set<String> hilos, long inicio)
            throws InterruptedException {
        int corregidos = 0;
        int aprobados = 0;
        int ilegibles = 0;
        int suma = 0;
        for (Future<Integer> f : notas) {
            try {
                int nota = f.get();         // espera a que esa corrección termine
                corregidos++;
                suma += nota;
                if (nota >= 5) {
                    aprobados++;
                }
            } catch (ExecutionException e) {
                ilegibles++;                // la excepción del call() llega aquí, envuelta
                System.out.println("  Ilegible: " + e.getCause().getMessage());
            }
        }
        System.out.printf("%-28s: %d corregidos, %d aprobados, %d ilegibles, media %.2f, %d hilos, %d ms%n",
                titulo, corregidos, aprobados, ilegibles, (double) suma / corregidos, hilos.size(),
                System.currentTimeMillis() - inicio);
    }

    public static void main(String[] args) throws InterruptedException {
        corregir(1);
        corregir(4);
        corregir(8);
        corregir(40);
        corregirConInvokeAll(8);
    }
}
