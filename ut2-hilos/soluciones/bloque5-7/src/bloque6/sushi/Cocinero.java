/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi
 *
 * Productor: prepara 12 platos (entre 50 y 150 ms cada uno) y los pone en la cinta.
 */
package bloque6.sushi;

public class Cocinero extends Thread {

    public static final int PLATOS = 12;

    private final Cinta cinta;

    public Cocinero(String nombre, Cinta cinta) {
        super(nombre);
        this.cinta = cinta;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= PLATOS; i++) {
                Thread.sleep(50 + (int) (Math.random() * 100));        // prepara el plato: 50-150 ms
                cinta.poner(getName(), getName().charAt(0) + "" + i);  // H1, H2... o Y1, Y2...
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
