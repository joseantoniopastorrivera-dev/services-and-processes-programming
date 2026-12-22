/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 *
 * E1.4 · Reflexión
 *
 * 1) while y no if: un hilo que sale de wait() no sabe si su condición se cumple. Lo ha despertado
 *    un notifyAll() que quizá era para otro (llega fresa y despierta a un cliente de chocolate),
 *    otro hilo pudo adelantarse y llevarse el pastel antes de que él recuperara el cerrojo, y Java
 *    permite despertares espurios. Con if seguiría adelante y haría remove() de un pastel que no
 *    está, o colocaría con el mostrador lleno. Con while vuelve a comprobar y, si no le toca, espera.
 * 2) notifyAll y no notify: en el mismo monitor esperan pasteleros (hueco libre) y clientes de dos
 *    tipos. notify() despierta a UNO cualquiera; si no le sirve, vuelve a esperar y el aviso se
 *    pierde: el que sí podía avanzar sigue dormido y el programa se puede quedar bloqueado.
 * 3) cerrar(): sin él, los dos clientes que no consiguen pastel se quedarían en wait() para siempre
 *    y el main nunca acabaría su join(). Por eso cerrar() pone la marca y hace notifyAll().
 */

package PSP.e1;

/**
 * Ejercicio E1.3 · Programa principal de la pastelería.
 *
 * Uso: Pasteleria <capacidad>   (capacidad del mostrador, entre 1 y 10)
 */
public class Pasteleria {

    /** Pasteles que hace cada pastelero. */
    private static final int PASTELES_POR_PASTELERO = 4;

    /** Número de clientes: la mitad quiere chocolate y la otra mitad fresa. */
    private static final int CLIENTES = 10;

    /**
     * @param args un argumento: la capacidad del mostrador
     */
    public static void main(String[] args) {
        int capacidad = leerCapacidad(args);
        Mostrador mostrador = new Mostrador(capacidad);
        System.out.println("Abre la pastelería (mostrador para " + capacidad + " pasteles)");

        Thread[] pasteleros = {
                new Thread(new Pastelero("Pastelero 1", "chocolate", PASTELES_POR_PASTELERO, mostrador)),
                new Thread(new Pastelero("Pastelero 2", "fresa", PASTELES_POR_PASTELERO, mostrador))
        };
        Thread[] clientes = new Thread[CLIENTES];
        for (int i = 0; i < CLIENTES; i++) {
            String tipo = (i % 2 == 0) ? "chocolate" : "fresa";   // 5 de chocolate y 5 de fresa
            clientes[i] = new Thread(new Cliente("Cliente " + (i + 1), tipo, mostrador));
        }

        for (Thread p : pasteleros) p.start();
        for (Thread c : clientes) c.start();

        try {
            for (Thread p : pasteleros) p.join();      // 1) esperar a que se hagan todos los pasteles
            mostrador.cerrar();                        // 2) cerrar: despierta a los que siguen esperando
            for (Thread c : clientes) c.join();        // 3) esperar a que se vayan todos los clientes
        } catch (InterruptedException e) {
            System.err.println("El programa principal ha sido interrumpido");
            Thread.currentThread().interrupt();
            return;
        }

        int vendidos = mostrador.getVendidos();
        System.out.println("RESUMEN");
        System.out.println("Pasteles vendidos: " + vendidos);
        System.out.println("Clientes sin pastel: " + (CLIENTES - vendidos));
    }

    /**
     * Valida el argumento. Si no es correcto, muestra el uso por la salida de error y termina con código 1.
     *
     * @param args argumentos del programa
     * @return la capacidad, entre 1 y 10
     */
    private static int leerCapacidad(String[] args) {
        try {
            if (args.length == 1) {
                int capacidad = Integer.parseInt(args[0]);
                if (capacidad >= 1 && capacidad <= 10) {
                    return capacidad;
                }
            }
        } catch (NumberFormatException e) {
            // cae al mensaje de uso
        }
        System.err.println("Uso: Pasteleria <capacidad>   (capacidad entre 1 y 10)");
        System.exit(1);
        return -1;                                     // no se llega: exit() termina el programa
    }
}
