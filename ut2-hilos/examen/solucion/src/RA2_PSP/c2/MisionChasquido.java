package RA2_PSP.c2;

/**
 * C2 a) Misión de Hulk: el chasquido.
 * Depende de las gemas (equipo) y del guantelete (Rocket).
 */
public class MisionChasquido extends Thread {

    private final String gemas;
    private final String guantelete;
    private String resultado;

    public MisionChasquido(String gemas, String guantelete) {
        this.gemas = gemas;
        this.guantelete = guantelete;
    }

    @Override
    public void run() {
        resultado = Laboratorio.chasquear(gemas, guantelete);
    }

    public String getResultado() {
        return resultado;
    }
}
