/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Para hacer una copia, el empleado necesita el escáner Y la impresora a la vez:
 * coge primero el recurso «primero» y, sin soltarlo, el «segundo».
 */
package bloque5.copisteria;

public class Empleado extends Thread {

    public static final int COPIAS = 5;

    private final Recurso primero;
    private final Recurso segundo;
    private int hechas = 0;

    public Empleado(String nombre, Recurso primero, Recurso segundo) {
        super(nombre);
        this.primero = primero;
        this.segundo = segundo;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= COPIAS; i++) {
                synchronized (primero) {                // coge el primer recurso (su cerrojo)
                    System.out.println(getName() + " coge " + primero + " (copia " + i + ")");
                    Thread.sleep(50);                   // prepara el original SIN soltar el primero
                    synchronized (segundo) {            // espera aquí si lo tiene el otro: interbloqueo
                        System.out.println(getName() + " coge " + segundo + " y hace la copia " + i);
                        Thread.sleep(50);               // hace la copia con los dos recursos
                        hechas++;                       // solo lo toca este hilo: no hace falta protegerlo
                    }                                   // suelta el segundo...
                }                                       // ...y después el primero
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }

    /** Solo es fiable después de join(). */
    public int getHechas() {
        return hechas;
    }
}
