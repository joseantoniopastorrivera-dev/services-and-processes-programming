/*
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * Buzón con wait() y notifyAll().
 * Cuenta las veces que un hilo se despierta de wait() (getEsperas()).
 */
package bloque6.buzon;

public class BuzonSincronizado implements Buzon {

    // TODO atributos

    @Override
    public void dejar(String carta) throws InterruptedException {
        // TODO
    }

    @Override
    public String recoger() throws InterruptedException {
        // TODO
        return null;
    }

    @Override
    public long getEsperas() {
        // TODO
        return 0;
    }
}
