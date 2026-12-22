/*
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos
 *
 * Lo que tiene que saber hacer cualquier cinta. Así los cocineros y los clientes
 * sirven para las tres versiones.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.sushi;

public interface Cinta {

    int CAPACIDAD = 5;

    void poner(String cocinero, String plato) throws InterruptedException;

    String coger(String cliente) throws InterruptedException;
}
