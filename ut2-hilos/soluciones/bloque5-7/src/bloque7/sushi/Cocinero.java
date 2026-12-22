/*
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos
 *
 * El mismo cocinero del 6.2, pero para cualquier Cinta.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.sushi;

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
                Thread.sleep(50 + (int) (Math.random() * 100));
                cinta.poner(getName(), getName().charAt(0) + "" + i);
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
