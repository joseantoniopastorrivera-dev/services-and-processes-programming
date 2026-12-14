/*
 * UT2 · Relación de ejercicios · Ejercicio 5.1 – La copistería
 *
 * Ana y Bruno piden los recursos en orden distinto y acaban bloqueados: el
 * programa no termina. Páralo, pero antes saca un volcado con jstack.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque5.copisteria;

public class Copisteria {

    static void abrir(Empleado ana, Empleado bruno) throws InterruptedException {
        ana.start();
        bruno.start();
        ana.join();
        bruno.join();
        System.out.println("Copias: Ana " + ana.getHechas() + ", Bruno " + bruno.getHechas());
    }

    public static void main(String[] args) throws InterruptedException {
        Recurso escaner = new Recurso("el escáner", 1);
        Recurso impresora = new Recurso("la impresora", 2);
        abrir(new Empleado("Ana", escaner, impresora), new Empleado("Bruno", impresora, escaner));
    }
}
