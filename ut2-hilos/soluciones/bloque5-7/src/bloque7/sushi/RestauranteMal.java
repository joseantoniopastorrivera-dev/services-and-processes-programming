/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.3 – La cinta del sushi con semáforos · pregunta 2
 *
 * Prueba la cinta con los acquire() en el orden equivocado.
 */
package bloque7.sushi;

public class RestauranteMal {

    public static void main(String[] args) throws InterruptedException {
        Restaurante.abrir("Mutex primero (mal a propósito)", new CintaSemaforosMal());
    }
}
