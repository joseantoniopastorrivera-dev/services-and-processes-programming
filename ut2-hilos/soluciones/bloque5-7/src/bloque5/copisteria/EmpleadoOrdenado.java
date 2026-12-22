/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Corrección: el mismo empleado, pero coge los recursos en un orden global,
 * sea cual sea el orden en que se los pasen. Rompe la espera circular.
 */
package bloque5.copisteria;

public class EmpleadoOrdenado extends Empleado {

    public EmpleadoOrdenado(String nombre, Recurso a, Recurso b) {
        // super() tiene que ser la primera instrucción: el orden se decide en la propia llamada.
        super(nombre, menor(a, b), mayor(a, b));
    }

    /** El recurso con el número de orden más bajo: se coge siempre primero. */
    private static Recurso menor(Recurso a, Recurso b) {
        return a.getOrden() < b.getOrden() ? a : b;
    }

    /** El recurso con el número de orden más alto: se coge siempre después. */
    private static Recurso mayor(Recurso a, Recurso b) {
        return a.getOrden() < b.getOrden() ? b : a;
    }
}
