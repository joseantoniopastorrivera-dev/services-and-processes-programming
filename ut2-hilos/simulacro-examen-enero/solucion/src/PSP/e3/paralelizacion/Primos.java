/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e3.paralelizacion;

/**
 * Ejercicio E3.3 · Caso de PARALELIZACIÓN: cuenta los primos de 1 a N repartiendo el rango entre
 * K hilos, y lo compara con la cuenta en un solo hilo.
 *
 * Uso: Primos <N> <hilos>   (N entre 2 y 50 000 000, hilos entre 1 y 16)
 */
public class Primos {

    public static void main(String[] args) throws InterruptedException {
        int n = 0, k = 0;
        try {
            if (args.length == 2) {
                n = Integer.parseInt(args[0]);
                k = Integer.parseInt(args[1]);
            }
        } catch (NumberFormatException e) {
            n = 0;
        }
        if (n < 2 || n > 50_000_000 || k < 1 || k > 16) {
            System.err.println("Uso: Primos <N> <hilos>   (N entre 2 y 50 000 000, hilos entre 1 y 16)");
            System.exit(1);
        }

        // 1) En paralelo: reparto en tramos iguales; el último se queda con el resto de la división.
        long t0 = System.currentTimeMillis();
        ContadorPrimos[] tareas = new ContadorPrimos[k];
        Thread[] hilos = new Thread[k];
        int tramo = n / k;
        for (int i = 0; i < k; i++) {
            int desde = i * tramo + 1;
            int hasta = (i == k - 1) ? n : (i + 1) * tramo;
            tareas[i] = new ContadorPrimos(desde, hasta);
            hilos[i] = new Thread(tareas[i], "Hilo " + (i + 1));
            hilos[i].start();               // primero se arrancan TODOS…
        }
        int total = 0;
        for (int i = 0; i < k; i++) {
            hilos[i].join();                // …y después se espera a todos (join dentro del primer bucle = secuencial)
            System.out.printf("%s [%d..%d]: %d primos%n", hilos[i].getName(),
                    i * tramo + 1, (i == k - 1) ? n : (i + 1) * tramo, tareas[i].getPrimos());
            total += tareas[i].getPrimos();
        }
        long tParalelo = System.currentTimeMillis() - t0;

        // 2) En secuencial, para comprobar el resultado y comparar tiempos.
        t0 = System.currentTimeMillis();
        ContadorPrimos todo = new ContadorPrimos(1, n);
        todo.run();                         // run() directo: se ejecuta en el hilo main, sin hilo nuevo
        long tSecuencial = System.currentTimeMillis() - t0;

        System.out.printf("Total con %d hilos: %d primos en %d ms%n", k, total, tParalelo);
        System.out.printf("Secuencial: %d primos en %d ms → %s%n", todo.getPrimos(), tSecuencial,
                total == todo.getPrimos() ? "CORRECTO" : "INCORRECTO");
    }
}
