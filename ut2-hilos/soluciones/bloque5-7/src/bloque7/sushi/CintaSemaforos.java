/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos
 *
 * La cinta del 6.2 con semáforos y sin wait()/notify().
 */
package bloque7.sushi;

import java.util.concurrent.Semaphore;

public class CintaSemaforos implements Cinta {

    // protected: la copia «mal a propósito» (CintaSemaforosMal) hereda de esta
    protected final String[] platos = new String[CAPACIDAD];   // el buffer circular
    protected int entrada = 0;
    protected int salida = 0;
    protected int cuantos = 0;                                  // solo para dibujar la cinta

    protected final Semaphore huecos = new Semaphore(CAPACIDAD); // huecos libres: empieza con 5
    protected final Semaphore llenos = new Semaphore(0);         // platos en la cinta: empieza con 0
    protected final Semaphore mutex = new Semaphore(1);          // protege el array: uno a la vez

    @Override
    public void poner(String cocinero, String plato) throws InterruptedException {
        huecos.acquire();               // 1.º reserva un hueco (si no hay, espera SIN tener el mutex)
        mutex.acquire();                // 2.º entra al array
        try {
            platos[entrada] = plato;
            entrada = (entrada + 1) % CAPACIDAD;
            cuantos++;
            mostrar(cocinero + " pone " + plato);
        } finally {
            mutex.release();
        }
        llenos.release();               // hay un plato más: puede despertar a un cliente
    }

    @Override
    public String coger(String cliente) throws InterruptedException {
        llenos.acquire();               // 1.º espera a que haya un plato
        mutex.acquire();                // 2.º entra al array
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
        huecos.release();               // queda un hueco: puede despertar a un cocinero
        return plato;
    }

    /** Dibuja la cinta, por ejemplo [###..] 3/5. Se llama con el mutex cogido. */
    protected void mostrar(String texto) {
        StringBuilder barra = new StringBuilder("[");
        for (int i = 0; i < CAPACIDAD; i++) {
            barra.append(i < cuantos ? '#' : '.');
        }
        System.out.println(barra + "] " + cuantos + "/" + CAPACIDAD + "  " + texto);
    }
}
