/*
 * UT2 · Relación de ejercicios · Ejercicio 6.3 – Ping-pong
 *
 * Guarda de quién es el turno. Debe servir para 2 jugadores y, en la ampliación, para 3.
 */
package bloque6.pingpong;

public class Mesa {

    // TODO atributos y constructor

    /** Espera hasta que sea el turno del jugador yo (0, 1, 2...). */
    public synchronized void esperarTurno(int yo) throws InterruptedException {
        // TODO
    }

    /** Pasa el turno al siguiente jugador. */
    public synchronized void pasarTurno() {
        // TODO
    }
}
