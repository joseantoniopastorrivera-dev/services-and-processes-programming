/*
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Un aparato de la copistería (el escáner o la impresora). Se usa como cerrojo:
 * quien está dentro de synchronized (recurso) lo tiene para él solo.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque5.copisteria;

public class Recurso {

    private final String nombre;
    private final int orden;      // para el orden global de la solución

    public Recurso(String nombre, int orden) {
        this.nombre = nombre;
        this.orden = orden;
    }

    public String getNombre() {
        return nombre;
    }

    public int getOrden() {
        return orden;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
