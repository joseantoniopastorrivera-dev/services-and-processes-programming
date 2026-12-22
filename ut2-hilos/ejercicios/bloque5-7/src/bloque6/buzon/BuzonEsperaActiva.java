/*
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * Buzón con ESPERA ACTIVA: mientras no puede seguir, el hilo da vueltas en un bucle.
 * Cuenta las vueltas en vacío (getEsperas()).
 */
package bloque6.buzon;

public class BuzonEsperaActiva implements Buzon {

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
