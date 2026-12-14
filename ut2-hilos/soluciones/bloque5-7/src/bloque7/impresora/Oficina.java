/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.2 – La impresora
 *
 * 3 oficinistas comparten la impresora: sin control, con semáforo y,
 * en la ampliación, con dos oficinistas impacientes (300 ms).
 */
package bloque7.impresora;

public class Oficina {

    static void trabajar(String titulo, Impresora impresora, long... paciencias) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        long inicio = System.currentTimeMillis();
        String[] nombres = {"Ana", "Luis", "Marta"};
        Oficinista[] oficinistas = new Oficinista[nombres.length];
        for (int i = 0; i < nombres.length; i++) {
            oficinistas[i] = new Oficinista(nombres[i], impresora, paciencias[i]);
            oficinistas[i].start();
        }
        int sinImprimir = 0;
        for (Oficinista o : oficinistas) {
            o.join();
            sinImprimir += o.getSinImprimir();
        }
        System.out.println("Tiempo: " + (System.currentTimeMillis() - inicio) + " ms · documentos sin imprimir: "
                + sinImprimir);
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        trabajar("Sin control", new ImpresoraSinControl(), 0, 0, 0);
        trabajar("Con semáforo", new Impresora(), 0, 0, 0);
        trabajar("Ampliación: Luis y Marta, impacientes (300 ms)", new Impresora(), 0, 300, 300);
    }
}
