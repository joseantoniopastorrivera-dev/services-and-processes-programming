package RA2_PSP.c2;

/*
 * C2 c) ¿Por qué no baja de 4 segundos?
 *
 * Porque hay misiones que no pueden empezar hasta que terminen otras. La cadena
 * más larga de misiones dependientes (el camino crítico) es:
 *     Tony (1,5 s) -> gemas (2 s) -> chasquido (0,5 s) = 4 s
 * Por muchos hilos que usemos, esa cadena tiene que hacerse en orden.
 * El guantelete (3 s) termina antes de que haya gemas (3,5 s), así que no retrasa nada.
 *
 * Si esperáramos a las TRES primeras misiones antes de lanzar las gemas, las gemas
 * empezarían en el segundo 3 (cuando acaba Rocket) en lugar del 1,5:
 *     3 + 2 + 0,5 = 5,5 s. Por eso hay que esperar SOLO a las misiones de las que se depende.
 */

/**
 * C2 b) Operación Guantelete con hilos: cada misión empieza en cuanto puede.
 */
public class OperacionParalela {

    public static void main(String[] args) throws InterruptedException {
        long inicio = System.currentTimeMillis();

        // 1. Las tres misiones independientes empiezan a la vez
        MisionViaje banner = new MisionViaje();
        MisionTrajes tony = new MisionTrajes();
        MisionGuantelete rocket = new MisionGuantelete();
        banner.start();
        tony.start();
        rocket.start();

        // 2. Las gemas necesitan el viaje y los trajes: esperamos SOLO a esas dos
        banner.join();
        tony.join();
        MisionGemas equipo = new MisionGemas(banner.getResultado(), tony.getResultado());
        equipo.start();

        // 3. El chasquido necesita las gemas y el guantelete
        equipo.join();
        rocket.join();
        MisionChasquido hulk = new MisionChasquido(equipo.getResultado(), rocket.getResultado());
        hulk.start();
        hulk.join();

        System.out.println(hulk.getResultado());
        System.out.println("Tiempo con hilos: " + (System.currentTimeMillis() - inicio) + " ms");
    }
}
