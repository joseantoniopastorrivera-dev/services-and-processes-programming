/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi · pregunta 2 (mal a propósito)
 *
 * La misma cinta con if en vez de while: al despertar NO se vuelve a comprobar.
 */
package bloque6.sushi;

public class CintaConIf extends Cinta {

    @Override
    public synchronized void poner(String cocinero, String plato) throws InterruptedException {
        if (cuantos == CAPACIDAD) {     // MAL: al despertar puede seguir llena (otro cocinero la llenó)
            wait();
        }
        platos[entrada] = plato;        // pisa un plato que nadie se ha comido
        entrada = (entrada + 1) % CAPACIDAD;
        cuantos++;                      // puede llegar a 6/5
        mostrar(cocinero + " pone " + plato);
        notifyAll();
    }

    @Override
    public synchronized String coger(String cliente) throws InterruptedException {
        if (cuantos == 0) {             // MAL: al despertar puede seguir vacía (otro cliente se lo llevó)
            wait();
        }
        String plato = platos[salida];  // puede ser null: un hueco vacío
        platos[salida] = null;
        salida = (salida + 1) % CAPACIDAD;
        cuantos--;                      // puede llegar a -1
        mostrar(cliente + " coge " + plato);
        notifyAll();
        return plato;
    }
}
