/*
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Corrección: los mismos empleados, que reciben los recursos en orden distinto,
 * pero los cogen siempre en el orden global. Termina siempre.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque5.copisteria;

public class CopisteriaOrdenada {

    public static void main(String[] args) throws InterruptedException {
        Recurso escaner = new Recurso("el escáner", 1);
        Recurso impresora = new Recurso("la impresora", 2);
        Copisteria.abrir(new EmpleadoOrdenado("Ana", escaner, impresora),
                new EmpleadoOrdenado("Bruno", impresora, escaner));
    }
}
