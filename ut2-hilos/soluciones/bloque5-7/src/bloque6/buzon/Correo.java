/*
 * UT2 · Relación de ejercicios · Ejercicio 6.1 – El buzón
 *
 * Prueba las dos versiones del buzón y compara cuántas veces han tenido que
 * esperar los hilos.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque6.buzon;

public class Correo {

    static void probar(String titulo, Buzon buzon) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        long inicio = System.currentTimeMillis();
        Cartero cartero = new Cartero(buzon);
        Vecino vecino = new Vecino(buzon);
        cartero.start();
        vecino.start();
        cartero.join();
        vecino.join();
        long tiempo = System.currentTimeMillis() - inicio;
        System.out.println(titulo + ": " + tiempo + " ms, esperas: " + buzon.getEsperas());
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        probar("Espera activa", new BuzonEsperaActiva());
        probar("wait() / notifyAll()", new BuzonSincronizado());
    }
}
