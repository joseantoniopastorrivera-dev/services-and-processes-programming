/*
 * UT2 · Relación de ejercicios · Ejercicio 6.5 – La pizarra
 *
 * Escritor: escribe APUNTES apuntes, uno cada 300 ms, y mide cuánto tiene que
 * esperar cada vez para poder escribir.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque6.pizarra;

public class Profesor extends Thread {

    public static final int APUNTES = 4;

    private final Pizarra pizarra;
    private long esperaMaxima = 0;

    public Profesor(Pizarra pizarra) {
        super("Profesor");
        this.pizarra = pizarra;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= APUNTES; i++) {
                Thread.sleep(300);
                long inicio = System.currentTimeMillis();
                pizarra.empezarEscribir();
                long espera = System.currentTimeMillis() - inicio;
                if (espera > esperaMaxima) {
                    esperaMaxima = espera;
                }
                try {
                    System.out.println("  Profesor escribe el apunte " + i + " tras esperar " + espera + " ms");
                    pizarra.escribir("Apunte " + i, 100);
                } finally {
                    pizarra.terminarEscribir();
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Profesor interrumpido");
        }
    }

    /** Solo es fiable después de join(). */
    public long getEsperaMaxima() {
        return esperaMaxima;
    }
}
