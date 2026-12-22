/*
 * UT2 · Relación de ejercicios · Ejercicio 7.5 – La montaña rusa
 *
 * Da VUELTAS vueltas: carga, recorre el circuito (1 s) y descarga.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.atraccion;

public class Vagon extends Thread {

    private final Atraccion atraccion;
    private final int vueltas;

    public Vagon(Atraccion atraccion, int vueltas) {
        super("Vagón");
        this.atraccion = atraccion;
        this.vueltas = vueltas;
    }

    @Override
    public void run() {
        try {
            for (int v = 1; v <= vueltas; v++) {
                atraccion.cargar();
                System.out.println("  Vuelta " + v + " en marcha...");
                Thread.sleep(1000);
                atraccion.descargar();
            }
        } catch (InterruptedException e) {
            System.out.println("Vagón interrumpido");
        }
    }
}
