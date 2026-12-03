package RA2_PSP.c3;

/**
 * C3 c) Reclutamiento: los cuatro reclutadores llenan el MISMO quinjet a la vez.
 * Hay que ejecutarlo varias veces: con hilos, que salga bien una vez no demuestra nada.
 */
public class Reclutamiento {

    private static final String[] RECLUTADORES = {"Fury", "Hill", "Coulson", "Carter"};
    private static final int VOLUNTARIOS_POR_RECLUTADOR = 50000;

    public static void main(String[] args) throws InterruptedException {
        Quinjet quinjet = new Quinjet();       // un único quinjet, compartido por todos
        Reclutador[] reclutadores = new Reclutador[RECLUTADORES.length];

        long inicio = System.currentTimeMillis();
        for (int i = 0; i < reclutadores.length; i++) {
            reclutadores[i] = new Reclutador(RECLUTADORES[i], quinjet, VOLUNTARIOS_POR_RECLUTADOR);
            reclutadores[i].start();
        }
        int embarcados = 0;
        for (Reclutador r : reclutadores) {
            r.join();
            embarcados += r.getEmbarcados();
        }
        long tiempo = System.currentTimeMillis() - inicio;

        int esperados = RECLUTADORES.length * VOLUNTARIOS_POR_RECLUTADOR;
        System.out.println();
        System.out.println("Voluntarios embarcados: " + embarcados + " (plazas: " + Quinjet.PLAZAS + ")");
        System.out.println("Plazas ocupadas:        " + quinjet.getOcupadas() + " (deben ser " + Quinjet.PLAZAS + ")");
        System.out.println("Voluntarios atendidos:  " + quinjet.getAtendidos() + " (deben ser " + esperados + ")");
        System.out.println("Tiempo: " + tiempo + " ms");
    }
}
