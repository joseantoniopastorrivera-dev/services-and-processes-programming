/*
 * UT2 · Relación de ejercicios · Ejercicio 6.5 – La pizarra
 *
 * Lector: mira la pizarra LECTURAS veces; cada lectura dura entre 200 y 400 ms
 * y entre una y otra apenas descansa.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque6.pizarra;

public class Alumno extends Thread {

    public static final int LECTURAS = 8;

    private final Pizarra pizarra;

    public Alumno(String nombre, Pizarra pizarra) {
        super(nombre);
        this.pizarra = pizarra;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < LECTURAS; i++) {
                pizarra.empezarLeer();
                try {
                    pizarra.leer(200 + (int) (Math.random() * 200));
                } finally {
                    pizarra.terminarLeer();
                }
                Thread.sleep((int) (Math.random() * 30));
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
