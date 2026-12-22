/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi · pregunta 3 (mal a propósito)
 *
 * La cinta correcta (con while) pero con notify(): despierta a UN hilo cualquiera,
 * que puede ser del mismo tipo que el que avisa (un cocinero despierta a otro cocinero).
 */
package bloque6.sushi;

public class CintaConNotify extends Cinta {

    @Override
    public synchronized void poner(String cocinero, String plato) throws InterruptedException {
        while (cuantos == CAPACIDAD) {
            wait();
        }
        platos[entrada] = plato;
        entrada = (entrada + 1) % CAPACIDAD;
        cuantos++;
        mostrar(cocinero + " pone " + plato);
        notify();                       // MAL: si despierta al otro cocinero, el aviso a los clientes se pierde
    }

    @Override
    public synchronized String coger(String cliente) throws InterruptedException {
        while (cuantos == 0) {
            wait();
        }
        String plato = platos[salida];
        platos[salida] = null;
        salida = (salida + 1) % CAPACIDAD;
        cuantos--;
        mostrar(cliente + " coge " + plato);
        notify();                       // MAL: si despierta a otro cliente, los cocineros siguen dormidos
        return plato;
    }
}
