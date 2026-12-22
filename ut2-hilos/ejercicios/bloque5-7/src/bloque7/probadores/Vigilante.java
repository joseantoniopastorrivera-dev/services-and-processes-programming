/*
 * UT2 · Relación de ejercicios · Ejercicio 7.1 – Los probadores
 *
 * Lleva la cuenta de cuántos clientes hay dentro de los probadores y del máximo
 * que ha llegado a haber, para comprobar que nunca pasa de 3.
 * No sustituye al semáforo: solo cuenta (por eso basta con synchronized).
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.probadores;

public class Vigilante {

    private int dentro = 0;
    private int maximo = 0;

    public synchronized void entra(String cliente) {
        dentro++;
        if (dentro > maximo) {
            maximo = dentro;
        }
        System.out.println(cliente + " entra en un probador  (ocupados: " + dentro + ")");
    }

    public synchronized void sale(String cliente) {
        dentro--;
        System.out.println(cliente + " sale del probador     (ocupados: " + dentro + ")");
    }

    public synchronized int getMaximo() {
        return maximo;
    }
}
