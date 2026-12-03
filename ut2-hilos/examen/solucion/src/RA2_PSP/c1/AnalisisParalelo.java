package RA2_PSP.c1;

import java.util.Arrays;

/**
 * C1 b) y c) Análisis del mensaje con 4 analistas en paralelo y JARVIS informando.
 */
public class AnalisisParalelo {

    private static final String[] NOMBRES = {"Natasha", "Clint", "Wanda", "Sam"};

    public static void main(String[] args) throws InterruptedException {
        String[] lineas = Escaner.leerLineas("mensaje_hydra.txt");
        System.out.println("Mensaje interceptado: " + lineas.length + " líneas");

        long inicio = System.currentTimeMillis();

        // c) JARVIS empieza a informar
        Jarvis jarvis = new Jarvis();
        jarvis.start();

        // b) Reparto de las líneas en 4 trozos. El último llega hasta el final,
        //    así recoge las líneas que sobran si la división no es exacta.
        int n = NOMBRES.length;
        int trozo = lineas.length / n;
        Analista[] analistas = new Analista[n];
        for (int i = 0; i < n; i++) {
            int desde = i * trozo;
            int hasta = desde + trozo;
            if (i == n - 1) {
                hasta = lineas.length;
            }
            analistas[i] = new Analista(NOMBRES[i], lineas, desde, hasta);
            analistas[i].start();          // primero se lanzan TODOS...
        }

        int[] total = new int[Escaner.VOCALES.length];   // [a, e, i, o, u]
        for (int i = 0; i < n; i++) {
            analistas[i].join();           // ...y después se espera a cada uno
            int[] suyas = analistas[i].getVocales();
            for (int v = 0; v < total.length; v++) {
                total[v] += suyas[v];
            }
        }
        long tiempo = System.currentTimeMillis() - inicio;

        // c) Los analistas han terminado: se interrumpe a JARVIS y se le espera
        jarvis.interrupt();
        jarvis.join();

        System.out.println("Total (a, e, i, o, u): " + Arrays.toString(total));
        System.out.println("Código secreto: " + Escaner.codigo(total));
        System.out.println("Tiempo con " + n + " analistas: " + tiempo + " ms");
    }
}
