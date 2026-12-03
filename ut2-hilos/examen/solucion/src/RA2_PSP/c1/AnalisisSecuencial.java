package RA2_PSP.c1;

import java.util.Arrays;

/**
 * Versión secuencial del análisis (YA HECHA, no hay que modificarla).
 *
 * Visión analiza él solo el mensaje completo. Ejecútala para saber cuál es el código
 * secreto y cuánto se tarda sin hilos.
 */
public class AnalisisSecuencial {

    public static void main(String[] args) {
        String[] lineas = Escaner.leerLineas("mensaje_hydra.txt");
        System.out.println("Mensaje interceptado: " + lineas.length + " líneas");

        long inicio = System.currentTimeMillis();
        int[] vocales = Escaner.contarVocales(lineas, 0, lineas.length);
        long tiempo = System.currentTimeMillis() - inicio;

        System.out.println("Visión ha encontrado (a, e, i, o, u): " + Arrays.toString(vocales));
        System.out.println("Código secreto: " + Escaner.codigo(vocales));
        System.out.println("Tiempo secuencial: " + tiempo + " ms");
    }
}
