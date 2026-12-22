/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e3.sincronizacion;

/**
 * Ejercicio E3.1 · Caso de SINCRONIZACIÓN: 4 puertas, 50 000 espectadores por puerta.
 */
public class Estadio {

    private static final int PUERTAS = 4;
    private static final int POR_PUERTA = 50_000;

    public static void main(String[] args) throws InterruptedException {
        Marcador marcador = new Marcador();
        Thread[] puertas = new Thread[PUERTAS];
        for (int i = 0; i < PUERTAS; i++) {
            puertas[i] = new Thread(new Puerta(POR_PUERTA, marcador), "Puerta " + (i + 1));
            puertas[i].start();
        }
        for (Thread p : puertas) {
            p.join();                       // sin join, el main leería el marcador antes de que acaben
        }

        int esperado = PUERTAS * POR_PUERTA;
        System.out.println("Entradas esperadas: " + esperado);
        System.out.println("Sin sincronizar:    " + marcador.getInseguro()
                + (marcador.getInseguro() == esperado ? "  (esta vez ha coincidido: repite)" : "  → se han perdido entradas"));
        System.out.println("Con synchronized:   " + marcador.getSeguro()
                + (marcador.getSeguro() == esperado ? "  → CORRECTO" : "  → INCORRECTO"));
    }
}
