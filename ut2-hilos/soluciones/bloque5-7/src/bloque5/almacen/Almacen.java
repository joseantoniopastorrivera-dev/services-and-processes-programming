/*
 * UT2 · Relación de ejercicios · Ejercicio 5.2 – El almacén robotizado
 *
 * Tres robots y tres estanterías en círculo. Se prueba:
 *  1. con lock(): se bloquean (interbloqueo);
 *  2. con tryLock y espera al azar: termina siempre;
 *  3. con tryLock sin espera al azar (ampliación): los tres sueltan y vuelven a
 *     intentarlo a la vez, una y otra vez, sin avanzar (livelock).
 * Si a los 3 s no han terminado, se da por hecho que no terminarán.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque5.almacen;

public class Almacen {

    static void trabajar(String titulo, Robot[] robots) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        long inicio = System.currentTimeMillis();
        for (Robot r : robots) {
            r.setDaemon(true);      // si se bloquean, no impiden que termine el programa
            r.start();
        }
        long limite = inicio + 3000;
        boolean bloqueado = false;
        for (Robot r : robots) {
            long queda = limite - System.currentTimeMillis();
            if (queda > 0) {
                r.join(queda);
            }
            if (r.isAlive()) {
                bloqueado = true;
            }
        }
        for (Robot r : robots) {
            System.out.println("  " + r.getName() + ": " + r.getHechos() + " movimientos, "
                    + r.getReintentos() + " reintentos");
        }
        int reintentos = 0;
        for (Robot r : robots) {
            reintentos += r.getReintentos();
        }
        if (bloqueado && reintentos == 0) {
            System.out.println("No terminan: están bloqueados esperando (interbloqueo)");
        } else if (bloqueado) {
            System.out.println("No terminan: no paran de reintentar, pero no avanzan (livelock)");
        } else {
            System.out.println("Terminado en " + (System.currentTimeMillis() - inicio) + " ms");
        }
        System.out.println();
    }

    static Estanteria[] estanterias() {
        return new Estanteria[]{new Estanteria("A"), new Estanteria("B"), new Estanteria("C")};
    }

    public static void main(String[] args) throws InterruptedException {
        Estanteria[] e = estanterias();
        trabajar("lock()", new Robot[]{new Robot("R1", e[0], e[1]), new Robot("R2", e[1], e[2]),
                new Robot("R3", e[2], e[0])});

        e = estanterias();
        trabajar("tryLock + espera al azar", new Robot[]{new RobotPrudente("R1", e[0], e[1], true),
                new RobotPrudente("R2", e[1], e[2], true), new RobotPrudente("R3", e[2], e[0], true)});

        e = estanterias();
        trabajar("tryLock sin espera al azar", new Robot[]{new RobotPrudente("R1", e[0], e[1], false),
                new RobotPrudente("R2", e[1], e[2], false), new RobotPrudente("R3", e[2], e[0], false)});
    }
}
