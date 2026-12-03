package RA2_PSP.c2;

/**
 * C2 a) Misión del equipo: recuperar las gemas.
 * Depende del viaje (Banner) y de los trajes (Tony): recibe sus resultados en el constructor.
 */
public class MisionGemas extends Thread {

    private final String viaje;
    private final String trajes;
    private String resultado;

    public MisionGemas(String viaje, String trajes) {
        this.viaje = viaje;
        this.trajes = trajes;
    }

    @Override
    public void run() {
        resultado = Laboratorio.recuperarGemas(viaje, trajes);
    }

    public String getResultado() {
        return resultado;
    }
}
