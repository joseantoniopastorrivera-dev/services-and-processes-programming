/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos · pregunta 2
 * (mal a propósito)
 *
 * Coge PRIMERO el mutex y después el semáforo que cuenta: interbloqueo.
 */
package bloque7.sushi;

public class CintaSemaforosMal extends CintaSemaforos {

    @Override
    public void poner(String cocinero, String plato) throws InterruptedException {
        mutex.acquire();                // MAL: entra al array...
        huecos.acquire();               // ...y, si la cinta está llena, se duerme CON el mutex
        try {
            platos[entrada] = plato;
            entrada = (entrada + 1) % CAPACIDAD;
            cuantos++;
            mostrar(cocinero + " pone " + plato);
        } finally {
            mutex.release();
        }
        llenos.release();
    }

    @Override
    public String coger(String cliente) throws InterruptedException {
        mutex.acquire();                // MAL: si la cinta está vacía, espera un plato con el mutex cogido
        llenos.acquire();               // y ningún cocinero puede entrar a ponerlo
        String plato;
        try {
            plato = platos[salida];
            platos[salida] = null;
            salida = (salida + 1) % CAPACIDAD;
            cuantos--;
            mostrar(cliente + " coge " + plato);
        } finally {
            mutex.release();
        }
        huecos.release();
        return plato;
    }
}
