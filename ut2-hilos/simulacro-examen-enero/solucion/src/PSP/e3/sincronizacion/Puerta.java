/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · Simulacro de examen UT2 (enero) · Solución
 * ============================================================
 */

package PSP.e3.sincronizacion;

/**
 * Ejercicio E3.1 · Una puerta del estadio: deja pasar a sus espectadores y anota cada entrada
 * en las dos cuentas del marcador compartido.
 */
public class Puerta implements Runnable {

    private final int espectadores;
    private final Marcador marcador;

    /**
     * @param espectadores personas que entran por esta puerta
     * @param marcador     marcador compartido
     */
    public Puerta(int espectadores, Marcador marcador) {
        this.espectadores = espectadores;
        this.marcador = marcador;
    }

    @Override
    public void run() {
        for (int i = 0; i < espectadores; i++) {
            marcador.sumarSeguro();
            marcador.sumarInseguro();
        }
    }
}
