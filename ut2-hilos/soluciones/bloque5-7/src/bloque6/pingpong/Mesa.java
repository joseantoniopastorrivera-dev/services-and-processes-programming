/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.3 – Ping-pong
 *
 * Guarda de quién es el turno. Sirve para cualquier número de jugadores.
 */
package bloque6.pingpong;

public class Mesa {

    protected final int jugadores;  // cuántos jugadores hay en la mesa
    protected int turno = 0;        // a quién le toca: 0 = el primero (PING o TIC)
    protected int golpes = 0;       // golpes dados en total (para ver si se ha atascado)

    public Mesa(int jugadores) {
        this.jugadores = jugadores;
    }

    /** Espera hasta que sea el turno del jugador yo (0, 1, 2...). */
    public synchronized void esperarTurno(int yo) throws InterruptedException {
        while (turno != yo) {       // no es mi turno: duermo y lo vuelvo a mirar al despertar
            wait();
        }
    }

    /** Pasa el turno al siguiente jugador. */
    public synchronized void pasarTurno() {
        golpes++;
        turno = (turno + 1) % jugadores;    // 0 → 1 → 0... o 0 → 1 → 2 → 0...: vale para N jugadores
        notifyAll();                        // despierta a todos; solo sigue aquel a quien le toca
    }

    public synchronized int getGolpes() {
        return golpes;
    }
}
