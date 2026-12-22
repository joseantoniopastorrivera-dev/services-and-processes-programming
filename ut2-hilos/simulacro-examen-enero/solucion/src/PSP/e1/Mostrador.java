/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e1;

import java.util.ArrayList;
import java.util.List;

/**
 * Ejercicio E1.1 · Mostrador de la pastelería: el MONITOR compartido por pasteleros y clientes.
 *
 * Todos los métodos son synchronized: solo un hilo a la vez puede estar dentro, y así wait() y
 * notifyAll() se pueden llamar (exigen tener el cerrojo del objeto).
 *
 * Hay dos esperas distintas sobre el MISMO objeto:
 * - un pastelero espera mientras el mostrador está lleno;
 * - un cliente espera mientras no hay pastel de SU tipo y la pastelería sigue abierta.
 * Como esperan cosas distintas en el mismo monitor, hay que despertar con notifyAll(): con notify()
 * se podría despertar a quien no le sirve el cambio (un cliente de fresa cuando llega chocolate) y
 * el aviso se perdería.
 */
public class Mostrador {

    /** Pasteles que caben a la vez en el mostrador. */
    private final int capacidad;

    /** Pasteles expuestos, por su tipo ("chocolate", "fresa"…). */
    private final List<String> pasteles = new ArrayList<>();

    /** true cuando la pastelería ha cerrado: ya no se van a hacer más pasteles. */
    private boolean cerrado = false;

    /** Pasteles vendidos en total. */
    private int vendidos = 0;

    /**
     * @param capacidad pasteles que caben a la vez en el mostrador (mayor que 0)
     */
    public Mostrador(int capacidad) {
        this.capacidad = capacidad;
    }

    /**
     * Un pastelero deja un pastel en el mostrador. Si está lleno, espera a que se vacíe un hueco.
     *
     * @param pastelero nombre del pastelero, para el mensaje
     * @param tipo      tipo del pastel
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     */
    public synchronized void colocar(String pastelero, String tipo) throws InterruptedException {
        while (pasteles.size() == capacidad) {       // while, no if: al despertar se vuelve a comprobar
            wait();
        }
        pasteles.add(tipo);
        System.out.printf("%s coloca un pastel de %s (en mostrador: %d)%n", pastelero, tipo, pasteles.size());
        notifyAll();                                 // puede haber clientes esperando este tipo
    }

    /**
     * Un cliente compra un pastel de un tipo. Si no hay, espera a que lo pongan o a que cierren.
     *
     * @param cliente nombre del cliente, para el mensaje
     * @param tipo    tipo de pastel que quiere
     * @return true si lo ha comprado; false si la pastelería cerró sin que hubiera
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     */
    public synchronized boolean comprar(String cliente, String tipo) throws InterruptedException {
        while (!pasteles.contains(tipo) && !cerrado) {
            wait();
        }
        if (!pasteles.contains(tipo)) {              // ha salido del while porque han cerrado
            System.out.printf("%s se va sin pastel de %s: la pastelería ha cerrado%n", cliente, tipo);
            return false;
        }
        pasteles.remove(tipo);                       // remove(Object): quita UNO de ese tipo
        vendidos++;
        System.out.printf("%s compra un pastel de %s (en mostrador: %d)%n", cliente, tipo, pasteles.size());
        notifyAll();                                 // ha quedado un hueco: puede haber pasteleros esperando
        return true;
    }

    /**
     * Cierra la pastelería y despierta a TODOS los que esperan, para que los clientes sin pastel
     * se vayan en lugar de quedarse bloqueados para siempre.
     */
    public synchronized void cerrar() {
        cerrado = true;
        System.out.println("La pastelería cierra: no se harán más pasteles");
        notifyAll();
    }

    /**
     * @return pasteles vendidos hasta ahora
     */
    public synchronized int getVendidos() {
        return vendidos;
    }
}
