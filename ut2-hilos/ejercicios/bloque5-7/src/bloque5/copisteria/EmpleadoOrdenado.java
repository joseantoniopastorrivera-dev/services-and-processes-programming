/*
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Corrección: el mismo empleado, pero coge los recursos en un orden global,
 * sea cual sea el orden en que se los pasen.
 */
package bloque5.copisteria;

public class EmpleadoOrdenado extends Empleado {

    public EmpleadoOrdenado(String nombre, Recurso a, Recurso b) {
        // TODO pasar a super() los recursos en el orden global (primero el de getOrden() menor)
        super(nombre, a, b);
    }
}
