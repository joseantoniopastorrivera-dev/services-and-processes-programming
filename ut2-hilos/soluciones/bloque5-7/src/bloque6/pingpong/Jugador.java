/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.3 – Ping-pong
 *
 * Un jugador da 10 golpes («PING», «PONG»...), siempre en su turno.
 */
package bloque6.pingpong;

public class Jugador extends Thread {

    public static final int GOLPES = 10;

    private final int yo;           // su número de turno: 0, 1, 2...
    private final Mesa mesa;

    public Jugador(String golpe, int yo, Mesa mesa) {
        super(golpe);               // el nombre del hilo es lo que grita: PING, PONG...
        this.yo = yo;
        this.mesa = mesa;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < GOLPES; i++) {
                mesa.esperarTurno(yo);              // duerme hasta que le toque
                System.out.print(getName() + " ");  // nadie más golpea hasta que pase el turno
                mesa.pasarTurno();                  // le toca al siguiente
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
