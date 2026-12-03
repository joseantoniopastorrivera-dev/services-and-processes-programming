package RA2_PSP.c2;

/**
 * C2 a) Misión de Rocket: construir el guantelete. No depende de ninguna otra misión.
 */
public class MisionGuantelete extends Thread {

    private String resultado;

    @Override
    public void run() {
        resultado = Laboratorio.construirGuantelete();
    }

    /** Devuelve el resultado de la misión (null mientras no haya terminado). */
    public String getResultado() {
        return resultado;
    }
}
