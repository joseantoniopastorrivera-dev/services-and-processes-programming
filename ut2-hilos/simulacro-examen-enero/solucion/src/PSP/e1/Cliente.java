package PSP.e1;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Cliente del ejercicio E1 (YA HECHO, no hay que modificarlo).
 *
 * Llega a la pastelería al cabo de un rato (entre 0 y 2000 ms) e intenta comprar un pastel del
 * tipo que quiere. Si le interrumpen mientras espera, se va.
 */
public class Cliente implements Runnable {

    private final String nombre;
    private final String tipo;
    private final Mostrador mostrador;

    /**
     * @param nombre    nombre del cliente, por ejemplo "Cliente 3"
     * @param tipo      tipo de pastel que quiere
     * @param mostrador mostrador compartido
     */
    public Cliente(String nombre, String tipo, Mostrador mostrador) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(0, 2001));
            System.out.println(nombre + " llega y quiere un pastel de " + tipo);
            mostrador.comprar(nombre, tipo);
        } catch (InterruptedException e) {
            System.out.println(nombre + " interrumpido: se va");
        }
    }
}
