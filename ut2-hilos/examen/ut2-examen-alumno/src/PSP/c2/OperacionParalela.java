/*
 * ============================================================
 *  Alumno/a: ________________________________________________
 *  TODO: escribe aquí tu nombre y apellidos antes de empezar.
 * ============================================================
 */

package PSP.c2;

/*
 * C2 c) ¿Por qué no baja de 4 segundos? ¿Cuánto tardaría si esperaras a las tres
 *       primeras misiones antes de lanzar la de las gemas? ¿Por qué?
 *
 * TODO: escribe aquí tu respuesta.
 */

/**
 * C2 b) Operación Guantelete con hilos: cada misión debe empezar en cuanto pueda.
 */
public class OperacionParalela {

    public static void main(String[] args) throws InterruptedException {
        long inicio = System.currentTimeMillis();

        // TODO b) Lanza las misiones respetando sus dependencias.
        //         Debe tardar unos 4 segundos.

        System.out.println("Tiempo con hilos: " + (System.currentTimeMillis() - inicio) + " ms");
    }
}
