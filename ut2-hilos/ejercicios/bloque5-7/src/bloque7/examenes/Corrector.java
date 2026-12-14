/*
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
        // TODO
    }

    public static void main(String[] args) throws InterruptedException {
        corregir(1);
        corregir(4);
        corregir(8);
        corregir(40);
    }
}
