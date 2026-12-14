/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.2 – La impresora
 *
 * Primera prueba: sin ningún control, las líneas de los documentos se mezclan.
 */
package bloque7.impresora;

public class ImpresoraSinControl extends Impresora {

    @Override
    public void imprimir(String oficinista, int documento) throws InterruptedException {
        imprimirLineas(oficinista, documento);      // sin semáforo: imprimen todos a la vez
    }
}
