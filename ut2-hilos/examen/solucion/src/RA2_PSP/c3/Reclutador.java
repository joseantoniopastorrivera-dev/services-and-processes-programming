package RA2_PSP.c3;

/**
 * C3 b) Reclutador: atiende a sus voluntarios uno detrás de otro e intenta embarcarlos
 * en el quinjet compartido.
 *
 * El contador de embarcados es solo de este hilo (cada reclutador tiene el suyo), así
 * que no hace falta sincronizarlo. Lo compartido es el quinjet.
 */
public class Reclutador extends Thread {

    private final Quinjet quinjet;
    private final int voluntarios;
    private int embarcados = 0;

    public Reclutador(String nombre, Quinjet quinjet, int voluntarios) {
        super(nombre);
        this.quinjet = quinjet;
        this.voluntarios = voluntarios;
    }

    @Override
    public void run() {
        for (int v = 1; v <= voluntarios; v++) {
            if (quinjet.embarcar(getName(), v)) {
                embarcados++;
            }
        }
    }

    public int getEmbarcados() {
        return embarcados;
    }
}
