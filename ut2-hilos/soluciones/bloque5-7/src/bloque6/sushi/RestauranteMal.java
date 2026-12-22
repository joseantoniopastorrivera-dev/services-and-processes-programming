/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.2 – La cinta del sushi · preguntas 2 y 3
 *
 * Prueba las dos copias «mal a propósito». Ejecútalo varias veces.
 */
package bloque6.sushi;

public class RestauranteMal {

    public static void main(String[] args) throws InterruptedException {
        Restaurante.abrir("if en vez de while", new CintaConIf());
        Restaurante.abrir("notify() en vez de notifyAll()", new CintaConNotify());
    }
}
