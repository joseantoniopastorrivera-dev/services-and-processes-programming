/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.4 – La cadena de montaje
 *
 * Segundo puesto: coge piezas de la primera bandeja, las pinta (300 ms)
 * y las deja en la segunda. Termina al coger una marca de FIN, que pasa al embalador.
 */
package bloque6.cadena;

public class Pintor extends Thread {

    private final Bandeja entrada;
    private final Bandeja salida;

    public Pintor(String nombre, Bandeja entrada, Bandeja salida) {
        super(nombre);
        this.entrada = entrada;
        this.salida = salida;
    }

    @Override
    public void run() {
        try {
            while (true) {                              // no sabe cuántas piezas hay
                String pieza = entrada.coger();
                if (pieza.equals(Bandeja.FIN)) {        // se acabó para él...
                    salida.poner(Bandeja.FIN);          // ...y avisa al embalador
                    return;                             // el hilo termina solo
                }
                Thread.sleep(300);                      // la pinta
                salida.poner(pieza);
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
