/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos
 *
 * Ampliación: la cinta con una ArrayBlockingQueue. La cola ya hace todo:
 * put() espera si está llena y take() espera si está vacía.
 */
package bloque7.sushi;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class CintaCola implements Cinta {

    private final BlockingQueue<String> platos = new ArrayBlockingQueue<>(CAPACIDAD);   // buffer de 5

    @Override
    public void poner(String cocinero, String plato) throws InterruptedException {
        platos.put(plato);              // si está llena, espera
        // size() se lee DESPUÉS de soltar el cerrojo interno: puede haber cambiado ya (solo es orientativo)
        System.out.println("~" + platos.size() + "/" + CAPACIDAD + "  " + cocinero + " pone " + plato);
    }

    @Override
    public String coger(String cliente) throws InterruptedException {
        String plato = platos.take();   // si está vacía, espera
        System.out.println("~" + platos.size() + "/" + CAPACIDAD + "  " + cliente + " coge " + plato);
        return plato;
    }
}
