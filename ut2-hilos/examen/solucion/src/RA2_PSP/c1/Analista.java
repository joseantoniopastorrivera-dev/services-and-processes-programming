package RA2_PSP.c1;

import java.util.Arrays;

/**
 * C1 a) Analista: hilo que cuenta las vocales de un trozo del mensaje (un grupo de líneas).
 *
 * Cada analista guarda su resultado en su propio atributo, así que no comparte
 * ningún dato modificable con los demás: no hace falta sincronizar nada.
 */
public class Analista extends Thread {

    private final String[] lineas;
    private final int inicio;
    private final int fin;
    private int[] vocales;   // [a, e, i, o, u]

    public Analista(String nombre, String[] lineas, int inicio, int fin) {
        super(nombre);
        this.lineas = lineas;
        this.inicio = inicio;
        this.fin = fin;
    }

    @Override
    public void run() {
        vocales = Escaner.contarVocales(lineas, inicio, fin);
        System.out.println(getName() + " ha analizado las líneas [" + inicio + ", " + fin + "): "
                + Arrays.toString(vocales));
    }

    /** Solo es fiable después de hacer join() sobre este hilo. */
    public int[] getVocales() {
        return vocales;
    }
}
