/*
 * ============================================================
 *  Alumno/a: José Antonio Pastor Rivera
 *  PSP · UT2 · Relación de ejercicios (bloques 5 a 7)
 * ============================================================
 *
 * UT2 · Relación de ejercicios · Ejercicio 7.1 – Los probadores
 *
 * Un cliente coge un probador, se prueba la ropa entre 0,5 y 1,5 s y lo deja libre.
 * Al entrar y al salir avisa al vigilante.
 */
package bloque7.probadores;

import java.util.concurrent.Semaphore;

public class Cliente extends Thread {

    private final Semaphore probadores;     // un permiso por probador libre
    private final Vigilante vigilante;

    public Cliente(String nombre, Semaphore probadores, Vigilante vigilante) {
        super(nombre);
        this.probadores = probadores;
        this.vigilante = vigilante;
    }

    @Override
    public void run() {
        try {
            System.out.println(getName() + " llega");
            probadores.acquire();           // FUERA del try: si falla, no tiene probador que devolver
            try {
                vigilante.entra(getName());
                Thread.sleep(500 + (int) (Math.random() * 1000));   // se prueba la ropa: 0,5-1,5 s
                vigilante.sale(getName());
            } finally {
                probadores.release();       // en finally: el probador se devuelve SIEMPRE
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrumpido");
        }
    }
}
