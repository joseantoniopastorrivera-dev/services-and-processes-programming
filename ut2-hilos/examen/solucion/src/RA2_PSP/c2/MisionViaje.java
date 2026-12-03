package RA2_PSP.c2;

/**
 * C2 a) Misión de Banner: calcular el viaje en el tiempo. No depende de ninguna otra misión.
 */
public class MisionViaje extends Thread {

    private String resultado;

    @Override
    public void run() {
        resultado = Laboratorio.calcularViaje();
    }

    /** Devuelve el resultado de la misión (null mientras no haya terminado). */
    public String getResultado() {
        return resultado;
    }
}
