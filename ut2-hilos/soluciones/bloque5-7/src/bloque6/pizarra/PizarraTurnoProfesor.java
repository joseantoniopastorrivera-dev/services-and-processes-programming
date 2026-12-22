/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 6.5 – La pizarra
 *
 * Ampliación: en cuanto el profesor está esperando, no entra a leer ningún alumno nuevo.
 */
package bloque6.pizarra;

public class PizarraTurnoProfesor extends Pizarra {

    private int escritoresEsperando = 0;    // profesores que quieren escribir y aún no han podido

    @Override
    public synchronized void empezarLeer() throws InterruptedException {
        while (escribiendo || escritoresEsperando > 0) {    // si el profesor espera, el alumno nuevo no entra
            wait();
        }
        lectores++;
    }

    @Override
    public synchronized void empezarEscribir() throws InterruptedException {
        escritoresEsperando++;              // a partir de aquí, cierra el paso a los lectores nuevos
        try {
            while (escribiendo || lectores > 0) {           // espera solo a que acaben los que ya leían
                wait();
            }
        } catch (InterruptedException e) {
            escritoresEsperando--;          // si lo interrumpen, deja de cerrar el paso...
            notifyAll();                    // ...y despierta a los alumnos que esperaban en la puerta
            throw e;
        }
        escritoresEsperando--;              // ya puede escribir: deja de contar como «esperando»
        escribiendo = true;
    }

    @Override
    public synchronized void terminarEscribir() {
        escribiendo = false;
        notifyAll();                        // despierta a los alumnos que se quedaron en la puerta
    }
}
