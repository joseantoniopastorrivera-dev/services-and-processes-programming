/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.3 – Ping-pong
 *
 * PING y PONG se alternan siempre, aunque se arranque primero PONG.
 */
package bloque6.pingpong;

public class Partido {

    public static void main(String[] args) throws InterruptedException {
        Mesa mesa = new Mesa(2);
        Jugador ping = new Jugador("PING", 0, mesa);    // turno 0: empieza él
        Jugador pong = new Jugador("PONG", 1, mesa);
        pong.start();                                   // PONG arranca primero... y espera su turno
        ping.start();
        pong.join();
        ping.join();
        System.out.println();
        System.out.println("Golpes: " + mesa.getGolpes());
    }
}
