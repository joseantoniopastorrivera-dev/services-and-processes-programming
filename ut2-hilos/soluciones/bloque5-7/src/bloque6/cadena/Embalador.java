/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.4 – La cadena de montaje
 *
 * Último puesto: embala las piezas pintadas (50 ms cada una).
 * Termina cuando le han llegado las marcas de FIN de todos los pintores.
 */
package bloque6.cadena;

import java.util.ArrayList;
import java.util.List;

public class Embalador extends Thread {

    private final Bandeja entrada;
    private final int pintores;                         // cuántas marcas de FIN tienen que llegar
    private final List<String> embaladas = new ArrayList<>();   // solo la usa este hilo

    public Embalador(Bandeja entrada, int pintores) {
        super("Embalador");
        this.entrada = entrada;
        this.pintores = pintores;
    }

    @Override
    public void run() {
        try {
            int fines = 0;
            while (fines < pintores) {                  // mientras quede algún pintor trabajando
                String pieza = entrada.coger();
                if (pieza.equals(Bandeja.FIN)) {
                    fines++;                            // un pintor menos
                } else {
                    Thread.sleep(50);                   // la embala
                    embaladas.add(pieza);
                }
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }

    /** Solo es fiable después de join(). */
    public List<String> getEmbaladas() {
        return embaladas;
    }
}
