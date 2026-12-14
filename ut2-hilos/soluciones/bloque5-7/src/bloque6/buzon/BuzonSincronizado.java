/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * Buzón con wait() y notifyAll().
 * Cuenta las veces que un hilo se despierta de wait() (getEsperas()).
 */
package bloque6.buzon;

public class BuzonSincronizado implements Buzon {

    private String carta = null;            // solo se toca con el cerrojo del buzón: no hace falta volatile
    private long esperas = 0;

    @Override
    public synchronized void dejar(String carta) throws InterruptedException {
        while (this.carta != null) {        // while: al despertar hay que volver a comprobarlo
            wait();                         // suelta el cerrojo y duerme sin gastar CPU
            esperas++;
        }
        this.carta = carta;
        notifyAll();                        // el buzón ha cambiado: despierta al vecino
    }

    @Override
    public synchronized String recoger() throws InterruptedException {
        while (carta == null) {
            wait();
            esperas++;
        }
        String leida = carta;
        carta = null;
        notifyAll();                        // vuelve a haber sitio: despierta al cartero
        return leida;
    }

    @Override
    public synchronized long getEsperas() {
        return esperas;
    }
}
