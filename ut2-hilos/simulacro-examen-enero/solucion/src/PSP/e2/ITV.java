/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 *
 * E2.4 · Reflexión
 *
 * 1) release() en finally: si la inspección lanza una excepción (por ejemplo, una interrupción)
 *    y el permiso no se devuelve, esa línea queda ocupada para siempre. Con tres líneas, tres
 *    fallos bastan para que ningún coche más pueda entrar y el programa se quede bloqueado.
 * 2) Semaphore(1) frente a synchronized: los dos dan exclusión mutua. synchronized libera el
 *    cerrojo solo al salir del bloque, aunque haya excepción; con el semáforo hay que hacer el
 *    release() a mano (en finally). A cambio, un semáforo lo puede liberar otro hilo y admite
 *    varios permisos, que es justo lo que necesitan las líneas.
 * 3) fair = true: los coches entran en las líneas por orden de llegada. Sin él, un coche podría
 *    quedarse esperando mucho mientras otros que llegan después le adelantan (inanición). El
 *    precio es algo menos de rendimiento.
 * 4) Torniquete: apertura empieza con 0 permisos, así que todos esperan. El encargado da UN
 *    permiso; el primer coche lo coge y lo devuelve, y así uno tras otro. Con release(n) habría
 *    que saber de antemano cuántos coches van a llegar.
 */

package PSP.e2;

/**
 * Ejercicio E2.3 · Programa principal de la ITV.
 *
 * Uso: ITV <coches> <lineas>   (coches entre 1 y 20, líneas entre 1 y 5)
 */
public class ITV {

    /**
     * @param args número de coches y número de líneas
     */
    public static void main(String[] args) {
        int[] valores = leerArgumentos(args);
        int numCoches = valores[0];
        int numLineas = valores[1];

        Estacion estacion = new Estacion(numLineas);
        System.out.printf("Jornada de ITV: %d coches y %d líneas%n", numCoches, numLineas);

        Thread encargado = new Thread(new Encargado(estacion));
        Thread[] coches = new Thread[numCoches];
        for (int i = 0; i < numCoches; i++) {
            coches[i] = new Thread(new Coche("Coche " + (i + 1), estacion));
        }

        encargado.start();
        for (Thread c : coches) c.start();

        try {
            encargado.join();
            for (Thread c : coches) c.join();
        } catch (InterruptedException e) {
            System.err.println("El programa principal ha sido interrumpido");
            Thread.currentThread().interrupt();
            return;
        }

        int max = estacion.getMaxOcupadas();
        System.out.println("RESUMEN");
        System.out.println("Coches atendidos: " + estacion.getAtendidos() + "/" + numCoches);
        System.out.printf("Máximo de líneas ocupadas a la vez: %d (límite %d) → %s%n",
                max, numLineas, max <= numLineas ? "CORRECTO" : "INCORRECTO");
    }

    /**
     * Valida los argumentos. Si no son correctos, muestra el uso por la salida de error y termina con código 1.
     *
     * @param args argumentos del programa
     * @return {coches, líneas}
     */
    private static int[] leerArgumentos(String[] args) {
        try {
            if (args.length == 2) {
                int coches = Integer.parseInt(args[0]);
                int lineas = Integer.parseInt(args[1]);
                if (coches >= 1 && coches <= 20 && lineas >= 1 && lineas <= 5) {
                    return new int[]{coches, lineas};
                }
            }
        } catch (NumberFormatException e) {
            // cae al mensaje de uso
        }
        System.err.println("Uso: ITV <coches> <lineas>   (coches entre 1 y 20, líneas entre 1 y 5)");
        System.exit(1);
        return null;                                   // no se llega: exit() termina el programa
    }
}
