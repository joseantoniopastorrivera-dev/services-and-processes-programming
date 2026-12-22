/*
 * UT2 · Relación de ejercicios · Ejercicio 7.5 – La montaña rusa
 *
 * Llega a la atracción en un momento cualquiera del primer segundo, sube, da
 * una vuelta y se baja.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.atraccion;

public class Pasajero extends Thread {

    private final Atraccion atraccion;

    public Pasajero(String nombre, Atraccion atraccion) {
        super(nombre);
        this.atraccion = atraccion;
    }

    @Override
    public void run() {
        try {
            Thread.sleep((int) (Math.random() * 1000));
            atraccion.subir(getName());
            atraccion.bajar(getName());
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
