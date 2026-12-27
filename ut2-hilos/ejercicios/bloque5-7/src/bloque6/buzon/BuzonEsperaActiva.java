/*
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * Buzón con ESPERA ACTIVA: mientras no puede seguir, el hilo da vueltas en un bucle.
 * Cuenta las vueltas en vacío (getEsperas()).
 */
package bloque6.buzon;

public class BuzonEsperaActiva implements Buzon {

    // TODO atributos
    // Volatile obliga a leer y escribir directamente en la memoria principal (RAM),
    // evitando que un hilo se quede atascado leyendo una copia vieja de su caché de CPU.
    private volatile String carta = null;

    //Contador de vueltas vacío. También con volatile para asegurar visibilidad al leerlo desde main
    private volatile long vueltas = 0;


    @Override
    public void dejar(String nuevaCarta) throws InterruptedException {
        // TODO
        // Mientras haya una carta dentro (buzón lleno), el cartero da vueltas consumiendo CPU.
        while (this.carta != null) {
            vueltas++;
            // Como la firma declara InterruptedException, es buena práctica comprobar si nos interrumpieron.
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
        }
        // En cuanto carta == null, el buzón está libre y depositamos la nueva carta.
        this.carta = nuevaCarta;
    }

    @Override
    public String recoger() throws InterruptedException {
        // TODO
        //Mientras no hay carta (buzón vacío),el vecino da vueltas en vacío.
        while (this.carta == null) {
            vueltas++;
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
        }
        // Guardamos la carta en una variable local antes de poner this.carta = null.
        // Si pusiéramos null primero, perderíamos la referencia o el cartero podría pisarla al instante.
        String leida = this.carta;
        // Vaciamos el buzón para el cartero vea que ya puede dejar la siguiente.
        this.carta = null;
        return leida;
    }

    @Override
    public long getEsperas() {
        // TODO
        //Devuelve el total de vueltas en vacío dadas por ambos hilos
        return vueltas;
    }
}
