/*
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * Un buzón con sitio para una sola carta. Lo comparten el cartero (productor)
 * y el vecino (consumidor).
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque6.buzon;

public interface Buzon {

    /** El cartero deja una carta. Si el buzón está lleno, espera a que el vecino la recoja. */
    void dejar(String carta) throws InterruptedException;

    /** El vecino recoge la carta. Si el buzón está vacío, espera a que llegue una. */
    String recoger() throws InterruptedException;

    /** Veces que los hilos han tenido que esperar (vueltas en vacío o despertares). */
    long getEsperas();
}
