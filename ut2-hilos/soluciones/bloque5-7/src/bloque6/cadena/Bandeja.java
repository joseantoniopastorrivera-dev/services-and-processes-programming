/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.4 – La cadena de montaje
 *
 * Bandeja entre dos puestos de la cadena: sitio para CAPACIDAD piezas.
 */
package bloque6.cadena;

import java.util.ArrayDeque;

public class Bandeja {

    public static final int CAPACIDAD = 3;

    /** Pieza especial que significa «se acabó»: no es una pieza de verdad. */
    public static final String FIN = "FIN";

    private final ArrayDeque<String> piezas = new ArrayDeque<>();   // cola FIFO: sale primero la que entró antes

    public synchronized void poner(String pieza) throws InterruptedException {
        while (piezas.size() == CAPACIDAD) {    // llena: el puesto anterior espera
            wait();
        }
        piezas.addLast(pieza);
        notifyAll();                            // puede haber alguien esperando una pieza
    }

    public synchronized String coger() throws InterruptedException {
        while (piezas.isEmpty()) {              // vacía: el puesto siguiente espera
            wait();
        }
        String pieza = piezas.removeFirst();
        notifyAll();                            // queda un hueco: puede haber alguien esperando para poner
        return pieza;
    }
}
