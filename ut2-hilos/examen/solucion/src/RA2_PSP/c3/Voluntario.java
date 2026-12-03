package RA2_PSP.c3;

/**
 * Voluntario (YA HECHA, no hay que modificarla).
 */
public class Voluntario {

    /**
     * S.H.I.E.L.D. comprueba la identidad del voluntario antes de dejarle ocupar
     * una plaza del quinjet. Tarda 10 ms.
     */
    public static void comprobarIdentidad() {
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
