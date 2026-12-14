/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi
 *
 * La cinta transportadora: sitio para CAPACIDAD platos.
 * La comparten varios cocineros (productores) y varios clientes (consumidores).
 */
package bloque6.sushi;

public class Cinta {

    public static final int CAPACIDAD = 5;

    // protected: las copias «mal a propósito» (CintaConIf, CintaConNotify) heredan de esta
    protected final String[] platos = new String[CAPACIDAD];   // el buffer circular
    protected int entrada = 0;      // posición donde se pone el siguiente plato
    protected int salida = 0;       // posición de donde se coge el siguiente plato
    protected int cuantos = 0;      // platos que hay en la cinta

    /** El cocinero pone un plato. Si la cinta está llena, espera. */
    public synchronized void poner(String cocinero, String plato) throws InterruptedException {
        while (cuantos == CAPACIDAD) {                  // while: al despertar, otro cocinero puede haberla llenado
            System.out.println("        (cinta llena: " + cocinero + " espera)");
            wait();
        }
        platos[entrada] = plato;
        entrada = (entrada + 1) % CAPACIDAD;            // al llegar al final, vuelve a la posición 0
        cuantos++;
        mostrar(cocinero + " pone " + plato);
        notifyAll();                                    // puede haber clientes esperando un plato
    }

    /** El cliente coge un plato. Si la cinta está vacía, espera. */
    public synchronized String coger(String cliente) throws InterruptedException {
        while (cuantos == 0) {                          // while: otro cliente puede haberse llevado el plato
            System.out.println("        (cinta vacía: " + cliente + " espera)");
            wait();
        }
        String plato = platos[salida];
        platos[salida] = null;                          // el hueco queda libre
        salida = (salida + 1) % CAPACIDAD;
        cuantos--;
        mostrar(cliente + " coge " + plato);
        notifyAll();                                    // puede haber cocineros esperando un hueco
        return plato;
    }

    /** Platos que hay ahora mismo en la cinta. */
    public synchronized int getCuantos() {
        return cuantos;
    }

    /** Dibuja la cinta, por ejemplo [###..] 3/5. Se llama con el cerrojo cogido. */
    protected void mostrar(String texto) {
        StringBuilder barra = new StringBuilder("[");
        for (int i = 0; i < CAPACIDAD; i++) {
            barra.append(i < cuantos ? '#' : '.');      // con un for no falla aunque cuantos se salga de 0..5
        }
        System.out.println(barra + "] " + cuantos + "/" + CAPACIDAD + "  " + texto);
    }
}
