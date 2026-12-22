/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.4 – La cadena de montaje
 *
 * Monta la cadena con 1, 2 y 4 pintores y mide cuánto tarda.
 */
package bloque6.cadena;

public class Fabrica {

    static void producir(int numPintores) throws InterruptedException {
        long inicio = System.currentTimeMillis();
        Bandeja cortadas = new Bandeja();
        Bandeja pintadas = new Bandeja();
        Cortadora cortadora = new Cortadora(cortadas, numPintores);
        Pintor[] pintores = new Pintor[numPintores];
        for (int i = 0; i < numPintores; i++) {
            pintores[i] = new Pintor("Pintor" + (i + 1), cortadas, pintadas);
        }
        Embalador embalador = new Embalador(pintadas, numPintores);

        cortadora.start();
        for (Pintor p : pintores) {
            p.start();
        }
        embalador.start();

        cortadora.join();               // todos terminan solos: sin System.exit() ni interrupt()
        for (Pintor p : pintores) {
            p.join();
        }
        embalador.join();
        System.out.printf("%d pintor(es): %d ms · embaladas %d: %s%n", numPintores,
                System.currentTimeMillis() - inicio, embalador.getEmbaladas().size(), embalador.getEmbaladas());
    }

    public static void main(String[] args) throws InterruptedException {
        producir(1);
        producir(2);
        producir(4);
    }
}
