package RA2_PSP.c2;

/**
 * C2 a) Misión de Tony: fabricar los trajes cuánticos. No depende de ninguna otra misión.
 */
public class MisionTrajes extends Thread {

    private String resultado;

    @Override
    public void run() {
        resultado = Laboratorio.fabricarTrajes();
    }

    /** Devuelve el resultado de la misión (null mientras no haya terminado). */
    public String getResultado() {
        return resultado;
    }
}
