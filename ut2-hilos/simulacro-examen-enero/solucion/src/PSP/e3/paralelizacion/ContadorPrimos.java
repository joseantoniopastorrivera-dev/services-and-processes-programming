/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e3.paralelizacion;

/**
 * Ejercicio E3.3 · Cuenta los primos de un tramo [desde, hasta]. Cada hilo guarda su resultado en
 * su PROPIO objeto: no hay datos compartidos que se escriban a la vez, así que no hace falta
 * synchronized. El main lee el resultado después del join(), que garantiza que lo ve actualizado.
 */
public class ContadorPrimos implements Runnable {

    private final int desde;
    private final int hasta;
    private int primos = 0;

    /**
     * @param desde primer número del tramo (incluido)
     * @param hasta último número del tramo (incluido)
     */
    public ContadorPrimos(int desde, int hasta) {
        this.desde = desde;
        this.hasta = hasta;
    }

    @Override
    public void run() {
        for (int n = desde; n <= hasta; n++) {
            if (esPrimo(n)) {
                primos++;
            }
        }
    }

    /** @return primos encontrados en el tramo (leer solo después del join) */
    public int getPrimos() {
        return primos;
    }

    /**
     * @param n número a comprobar
     * @return true si n es primo
     */
    public static boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int d = 2; (long) d * d <= n; d++) {
            if (n % d == 0) return false;
        }
        return true;
    }
}
