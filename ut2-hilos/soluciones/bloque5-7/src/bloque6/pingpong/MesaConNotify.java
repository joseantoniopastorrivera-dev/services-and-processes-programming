/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.3 – Ping-pong · ampliación (mal a propósito)
 *
 * La misma mesa con notify(): despierta a UN jugador cualquiera, no necesariamente al del turno.
 */
package bloque6.pingpong;

public class MesaConNotify extends Mesa {

    public MesaConNotify(int jugadores) {
        super(jugadores);
    }

    @Override
    public synchronized void pasarTurno() {
        golpes++;
        turno = (turno + 1) % jugadores;
        notify();       // con 3 jugadores puede despertar al que NO le toca: vuelve a dormir y nadie avisa más
    }
}
