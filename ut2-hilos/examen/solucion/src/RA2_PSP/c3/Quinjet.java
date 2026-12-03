package RA2_PSP.c3;

/**
 * C3 a) El quinjet que lleva a los voluntarios a Nueva York (SOLUCIÓN).
 *
 * Los cuatro reclutadores usan el MISMO objeto, así que ocupadas y atendidos son
 * datos compartidos:
 *  - Comprobar si hay plaza y ocuparla tiene que ir en la MISMA sección crítica.
 *    Si no, varios reclutadores ven la última plaza libre a la vez (mientras se
 *    comprueba la identidad, nadie ha sumado todavía) y suben más de 10.
 *  - atendidos++ no es atómico (leer, sumar, escribir): sin protegerlo se pierden
 *    incrementos.
 * Se usan dos cerrojos porque son datos independientes: mientras un reclutador
 * embarca a alguien (y espera 10 ms a la comprobación de identidad), los demás
 * pueden seguir registrando atendidos sin esperarle.
 */
public class Quinjet {

    public static final int PLAZAS = 10;

    private int ocupadas = 0;
    private int atendidos = 0;

    private final Object cerrojoPlazas = new Object();
    private final Object cerrojoAtendidos = new Object();

    /** Devuelve true si el voluntario sube al quinjet y false si ya está lleno. */
    public boolean embarcar(String reclutador, int voluntario) {
        synchronized (cerrojoAtendidos) {
            atendidos++;
        }

        int plaza;
        synchronized (cerrojoPlazas) {
            if (ocupadas >= PLAZAS) {
                return false;
            }
            Voluntario.comprobarIdentidad();
            ocupadas++;
            plaza = ocupadas;          // copia local para usarla fuera
        }

        // El mensaje no toca datos compartidos: puede ir fuera de la sección crítica
        System.out.println(reclutador + " embarca al voluntario " + voluntario
                + " -> plaza " + plaza + "/" + PLAZAS);
        return true;
    }

    public int getOcupadas() {
        synchronized (cerrojoPlazas) {
            return ocupadas;
        }
    }

    public int getAtendidos() {
        synchronized (cerrojoAtendidos) {
            return atendidos;
        }
    }
}
