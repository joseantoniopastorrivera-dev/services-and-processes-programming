package RA2_PSP.c1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Escáner de S.H.I.E.L.D. (YA HECHO, no hay que modificarlo).
 *
 * El escáner revisa cada línea del mensaje en busca de trampas de Hydra antes de
 * contar sus vocales, así que tarda un poco en cada línea (unos milisegundos).
 */
public class Escaner {

    /**
     * Lee el fichero de texto y devuelve sus líneas en un array.
     * Ejemplo: String[] lineas = Escaner.leerLineas("mensaje_hydra.txt");
     */
    public static String[] leerLineas(String fichero) {
        try {
            List<String> lineas = Files.readAllLines(Paths.get(fichero), StandardCharsets.UTF_8);
            return lineas.toArray(new String[0]);
        } catch (IOException e) {
            throw new RuntimeException("No se puede leer " + fichero
                    + ": comprueba que está en la carpeta del proyecto", e);
        }
    }

    /** Vocales en el orden en que se devuelven: VOCALES[0] es la 'a', VOCALES[4] es la 'u'. */
    public static final char[] VOCALES = {'a', 'e', 'i', 'o', 'u'};

    /**
     * Cuenta cuántas veces aparece cada vocal (con o sin tilde) en las líneas entre
     * las posiciones desde (incluida) y hasta (excluida).
     * Devuelve un array de 5 posiciones: [a, e, i, o, u].
     * Ejemplo: contarVocales(lineas, 0, lineas.length) analiza el mensaje completo.
     */
    public static int[] contarVocales(String[] lineas, int desde, int hasta) {
        int[] cuenta = new int[VOCALES.length];
        for (int i = desde; i < hasta; i++) {
            revisarTrampas();
            for (char c : lineas[i].toLowerCase().toCharArray()) {
                int pos = "aeiou".indexOf(c);
                if (pos < 0) {
                    pos = "áéíóú".indexOf(c);
                }
                if (pos < 0 && c == 'ü') {
                    pos = 4;
                }
                if (pos >= 0) {
                    cuenta[pos]++;
                }
            }
        }
        return cuenta;
    }

    /**
     * Construye el código secreto a partir de la cuenta de cada vocal.
     * Ejemplo: codigo(new int[]{10, 20, 30, 40, 50}) devuelve "10-20-30-40-50".
     */
    public static String codigo(int[] vocales) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vocales.length; i++) {
            if (i > 0) {
                sb.append('-');
            }
            sb.append(vocales[i]);
        }
        return sb.toString();
    }

    /** Simula el tiempo que tarda el escáner en revisar una línea. */
    private static void revisarTrampas() {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
