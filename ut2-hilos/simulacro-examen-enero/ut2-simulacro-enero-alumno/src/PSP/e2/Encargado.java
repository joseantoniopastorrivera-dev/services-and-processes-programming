package PSP.e2;

/**
 * Encargado del ejercicio E2 (YA HECHO, no hay que modificarlo).
 *
 * Tarda un segundo en preparar la estación y después la abre.
 */
public class Encargado implements Runnable {

    private final Estacion estacion;

    /**
     * @param estacion estación compartida
     */
    public Encargado(Estacion estacion) {
        this.estacion = estacion;
    }

    @Override
    public void run() {
        try {
            System.out.println("El encargado prepara la estación...");
            Thread.sleep(1000);
            estacion.abrir();
        } catch (InterruptedException e) {
            System.out.println("El encargado ha sido interrumpido: la estación no abre");
        }
    }
}
