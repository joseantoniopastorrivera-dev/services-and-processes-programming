/*
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Ampliación: la versión que se bloquea, con un vigilante que lo detecta.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque5.copisteria;

public class CopisteriaVigilada {

    public static void main(String[] args) throws InterruptedException {
        Recurso escaner = new Recurso("el escáner", 1);
        Recurso impresora = new Recurso("la impresora", 2);
        Vigilante vigilante = new Vigilante(new Recurso[]{escaner, impresora});
        vigilante.setDaemon(true);      // no impide que el programa termine si todo va bien
        vigilante.start();
        Copisteria.abrir(new Empleado("Ana", escaner, impresora), new Empleado("Bruno", impresora, escaner));
    }
}
