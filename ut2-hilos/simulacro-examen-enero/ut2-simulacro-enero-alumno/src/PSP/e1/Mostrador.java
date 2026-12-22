/*
 * ============================================================
 *  Alumno/a: ________________________________________________
 *  TODO: escribe aquí tu nombre y apellidos antes de empezar.
 * ============================================================
 */

package PSP.e1;

/**
 * Ejercicio E1.1: mostrador de la pastelería, el monitor compartido por pasteleros y clientes.
 * Usa synchronized, wait() y notifyAll().
 */
public class Mostrador {

    // TODO: atributos

    public Mostrador(int capacidad) {
        // TODO
    }

    public synchronized void colocar(String pastelero, String tipo) throws InterruptedException {
        // TODO
    }

    public synchronized boolean comprar(String cliente, String tipo) throws InterruptedException {
        // TODO
        return false;
    }

    public synchronized void cerrar() {
        // TODO
    }

    public synchronized int getVendidos() {
        // TODO
        return 0;
    }
}
