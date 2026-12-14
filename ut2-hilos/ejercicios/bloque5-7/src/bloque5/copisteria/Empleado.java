/*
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
        // TODO hacer COPIAS copias: synchronized sobre primero y, dentro, sobre segundo
    }

    public int getHechas() {
        return hechas;
    }
}
