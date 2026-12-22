/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.2 – La impresora
 *
 * Manda 2 documentos a la impresora. Si paciencia > 0 (ampliación), es impaciente:
 * espera como mucho esos milisegundos y, si no, deja el documento para luego.
 */
package bloque7.impresora;

public class Oficinista extends Thread {

    public static final int DOCUMENTOS = 2;

    private final Impresora impresora;
    private final long paciencia;       // 0 = paciente: espera lo que haga falta
    private int sinImprimir = 0;        // solo lo escribe este hilo; se lee después de join()

    public Oficinista(String nombre, Impresora impresora, long paciencia) {
        super(nombre);
        this.impresora = impresora;
        this.paciencia = paciencia;
    }

    @Override
    public void run() {
        try {
            for (int doc = 1; doc <= DOCUMENTOS; doc++) {
                if (paciencia == 0) {
                    impresora.imprimir(getName(), doc);
                } else if (!impresora.imprimirSiPuedo(getName(), doc, paciencia)) {
                    sinImprimir++;
                    System.out.println("  " + getName() + " se cansa de esperar: deja el documento "
                            + doc + " para luego");
                }
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }

    public int getSinImprimir() {
        return sinImprimir;
    }
}
