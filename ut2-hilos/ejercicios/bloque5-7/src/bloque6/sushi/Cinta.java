/*
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi
 *
 * La cinta transportadora: sitio para CAPACIDAD platos.
 * La comparten varios cocineros (productores) y varios clientes (consumidores).
 */
package bloque6.sushi;

public class Cinta {

    public static final int CAPACIDAD = 5;

    // TODO atributos (el array de platos y lo que necesites para usarlo como buffer circular)

    /** El cocinero pone un plato. Si la cinta está llena, espera. */
    public synchronized void poner(String cocinero, String plato) throws InterruptedException {
        // TODO
    }

    /** El cliente coge un plato. Si la cinta está vacía, espera. */
    public synchronized String coger(String cliente) throws InterruptedException {
        // TODO
        return null;
    }

    /** Platos que hay ahora mismo en la cinta. */
    public synchronized int getCuantos() {
        // TODO
        return 0;
    }
}
