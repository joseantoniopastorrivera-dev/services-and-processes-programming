/*
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos
 *
 * El mismo cliente del 6.2, pero para cualquier Cinta.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.sushi;

public class Cliente extends Thread {

    public static final int PLATOS = 8;

    private final Cinta cinta;
    private int comidos = 0;

    public Cliente(String nombre, Cinta cinta) {
        super(nombre);
        this.cinta = cinta;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= PLATOS; i++) {
                if (cinta.coger(getName()) != null) {
                    comidos++;
                }
                Thread.sleep(200 + (int) (Math.random() * 300));
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }

    public int getComidos() {
        return comidos;
    }
}
