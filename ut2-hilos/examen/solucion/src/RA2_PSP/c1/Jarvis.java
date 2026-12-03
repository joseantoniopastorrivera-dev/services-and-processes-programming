package RA2_PSP.c1;

/**
 * C1 c) JARVIS: informa cada 300 ms hasta que lo interrumpen.
 */
public class Jarvis extends Thread {

    @Override
    public void run() {
        // El try-catch va FUERA del bucle: al recibir la interrupción se sale del
        // bucle y el hilo termina. Si estuviera dentro, la excepción solo cortaría
        // una espera y JARVIS seguiría hablando para siempre.
        try {
            while (true) {
                System.out.println("JARVIS: analizando el mensaje...");
                Thread.sleep(300);
            }
        } catch (InterruptedException e) {
            System.out.println("JARVIS: análisis completado, me desconecto");
        }
    }
}
