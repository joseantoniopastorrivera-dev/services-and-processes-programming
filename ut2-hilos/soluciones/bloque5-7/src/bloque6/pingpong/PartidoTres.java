/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.3 – Ping-pong
 *
 * Ampliación: TIC, TAC y TOC, con la misma clase Jugador.
 * Prueba notifyAll() (Mesa) y notify() (MesaConNotify), con tres y con dos jugadores.
 */
package bloque6.pingpong;

public class PartidoTres {

    /** Juega un partido; si a los 2 s no ha terminado, se da por atascado. */
    static void jugar(String titulo, Mesa mesa, String... golpes) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        Jugador[] jugadores = new Jugador[golpes.length];
        for (int i = golpes.length - 1; i >= 0; i--) {      // arrancan al revés: el último primero
            jugadores[i] = new Jugador(golpes[i], i, mesa);
            jugadores[i].setDaemon(true);                   // si se atascan, no impiden que acabe el programa
            jugadores[i].start();
        }
        boolean atascado = false;
        for (Jugador j : jugadores) {
            j.join(2000);
            atascado |= j.isAlive();
        }
        System.out.println();
        System.out.println((atascado ? "¡ATASCADO! Todos dormidos tras " : "Terminado: ")
                + mesa.getGolpes() + " de " + golpes.length * Jugador.GOLPES + " golpes");
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        jugar("3 jugadores con notifyAll()", new Mesa(3), "TIC", "TAC", "TOC");
        jugar("3 jugadores con notify()", new MesaConNotify(3), "TIC", "TAC", "TOC");
        jugar("2 jugadores con notify()", new MesaConNotify(2), "PING", "PONG");
    }
}
