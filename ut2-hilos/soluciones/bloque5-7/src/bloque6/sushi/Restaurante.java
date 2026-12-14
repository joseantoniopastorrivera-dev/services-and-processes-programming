/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi
 *
 * 2 cocineros y 3 clientes comparten la cinta.
 */
package bloque6.sushi;

public class Restaurante {

    /** Abre el restaurante con una cinta y comprueba el resultado. Lo reutiliza RestauranteMal. */
    static void abrir(String titulo, Cinta cinta) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        Cocinero[] cocineros = {new Cocinero("Hiro", cinta), new Cocinero("Yuki", cinta)};
        Cliente[] clientes = {new Cliente("Ana", cinta), new Cliente("Luis", cinta), new Cliente("Marta", cinta)};
        Thread[] todos = {cocineros[0], cocineros[1], clientes[0], clientes[1], clientes[2]};
        for (Thread h : todos) {
            h.setDaemon(true);          // si una copia mala se queda bloqueada, no impide acabar
            h.start();
        }
        long limite = System.currentTimeMillis() + 10_000;
        boolean bloqueado = false;
        for (Thread h : todos) {
            h.join(Math.max(1, limite - System.currentTimeMillis()));   // como mucho 10 s en total
            bloqueado |= h.isAlive();
        }
        int preparados = cocineros.length * Cocinero.PLATOS;
        int comidos = 0;
        for (Cliente c : clientes) {
            comidos += c.getComidos();  // cada contador es de un hilo; si ha terminado, join() garantiza ver su valor
        }
        System.out.println("Preparados: " + preparados + " · comidos: " + comidos
                + " · quedan en la cinta: " + cinta.getCuantos());
        if (bloqueado) {
            System.out.println("¡FALLO! Se han quedado hilos esperando para siempre");
        } else if (comidos == preparados && cinta.getCuantos() == 0) {
            System.out.println("OK: se han comido todos los platos y la cinta ha quedado vacía");
        } else {
            System.out.println("¡FALLO! Los platos no cuadran");
        }
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        abrir("Cinta con while + wait() + notifyAll()", new Cinta());
    }
}
