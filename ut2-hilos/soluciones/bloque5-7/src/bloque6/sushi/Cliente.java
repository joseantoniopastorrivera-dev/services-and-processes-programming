/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi
 *
 * Consumidor: coge 8 platos de la cinta y tarda entre 200 y 500 ms en comer cada uno.
 */
package bloque6.sushi;

public class Cliente extends Thread {

    public static final int PLATOS = 8;

    private final Cinta cinta;
    private int comidos = 0;        // solo lo escribe este hilo; el main lo lee después de join()

    public Cliente(String nombre, Cinta cinta) {
        super(nombre);
        this.cinta = cinta;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= PLATOS; i++) {
                if (cinta.coger(getName()) != null) {             // null solo en las copias que fallan
                    comidos++;
                }
                Thread.sleep(200 + (int) (Math.random() * 300));  // se lo come: 200-500 ms
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }

    public int getComidos() {
        return comidos;
    }
}
