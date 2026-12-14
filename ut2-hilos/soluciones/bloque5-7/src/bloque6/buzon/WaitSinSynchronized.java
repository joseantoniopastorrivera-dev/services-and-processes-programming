/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón · pregunta 3 (mal a propósito)
 *
 * Llama a wait() sin tener el cerrojo del objeto.
 */
package bloque6.buzon;

public class WaitSinSynchronized {

    private String carta = null;

    /** Igual que recoger() del buzón bueno, pero el método NO es synchronized. */
    public String recoger() throws InterruptedException {
        while (carta == null) {
            wait();                 // IllegalMonitorStateException: el hilo no tiene el cerrojo de this
        }
        return carta;
    }

    public static void main(String[] args) throws InterruptedException {
        try {
            new WaitSinSynchronized().recoger();
        } catch (IllegalMonitorStateException e) {
            System.out.println("Excepción: " + e);
        }
    }
}
