/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * Buzón con ESPERA ACTIVA: mientras no puede seguir, el hilo da vueltas en un bucle.
 * Cuenta las vueltas en vacío (getEsperas()).
 * Solo vale para UN cartero y UN vecino: comprobar y cambiar la carta no es atómico.
 */
package bloque6.buzon;

public class BuzonEsperaActiva implements Buzon {

    private volatile String carta = null;   // volatile: sin él, el bucle podría no ver nunca el cambio
    private long vueltasCartero = 0;        // cada contador lo escribe un solo hilo:
    private long vueltasVecino = 0;         // no hay carrera al sumar

    @Override
    public void dejar(String carta) throws InterruptedException {
        while (this.carta != null) {        // lleno: da vueltas gastando CPU hasta que se vacíe
            vueltasCartero++;
        }
        this.carta = carta;                 // la escritura volatile la hace visible al vecino
    }

    @Override
    public String recoger() throws InterruptedException {
        while (carta == null) {             // vacío: da vueltas hasta que llegue una carta
            vueltasVecino++;
        }
        String leida = carta;
        carta = null;                       // deja el buzón vacío para el cartero
        return leida;
    }

    /** Solo es fiable después de join() de los dos hilos. */
    @Override
    public long getEsperas() {
        return vueltasCartero + vueltasVecino;
    }
}
