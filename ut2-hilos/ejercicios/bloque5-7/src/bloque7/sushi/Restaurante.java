/*
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos
 *
 * Prueba una cinta con 2 cocineros y 3 clientes: primero la de los tres
 * semáforos y después la de la ArrayBlockingQueue (ampliación). Si a los 5 s
 * no han terminado, se dan por bloqueados.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.sushi;

public class Restaurante {

    static void abrir(String titulo, Cinta cinta) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        long inicio = System.currentTimeMillis();
        Thread[] hilos = {new Cocinero("Hiro", cinta), new Cocinero("Yuki", cinta),
                new Cliente("Ana", cinta), new Cliente("Luis", cinta), new Cliente("Marta", cinta)};
        for (Thread h : hilos) {
            h.setDaemon(true);      // si se bloquean, no impiden que termine el programa
            h.start();
        }
        long limite = System.currentTimeMillis() + 5000;
        boolean bloqueado = false;
        int comidos = 0;
        for (Thread h : hilos) {
            long queda = limite - System.currentTimeMillis();
            if (queda > 0) {
                h.join(queda);
            }
            if (h.isAlive()) {
                bloqueado = true;
            } else if (h instanceof Cliente) {
                comidos += ((Cliente) h).getComidos();
            }
        }
        if (bloqueado) {
            System.out.println("¡Se han quedado bloqueados! (interbloqueo)");
        } else {
            System.out.println("Platos comidos: " + comidos + " de " + 2 * Cocinero.PLATOS
                    + " · " + (System.currentTimeMillis() - inicio) + " ms");
        }
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        abrir("Tres semáforos", new CintaSemaforos());
        abrir("ArrayBlockingQueue", new CintaCola());
    }
}
