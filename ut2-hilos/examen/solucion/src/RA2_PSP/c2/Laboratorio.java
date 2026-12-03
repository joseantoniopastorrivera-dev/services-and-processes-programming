package RA2_PSP.c2;

/**
 * Laboratorio de los Vengadores (YA HECHO, no hay que modificarlo).
 *
 * Cada método simula una misión: tarda un tiempo y devuelve su resultado.
 */
public class Laboratorio {

    private static final long INICIO = System.currentTimeMillis();

    /** Banner calcula la ruta del viaje en el tiempo. Tarda 1 s. */
    public static String calcularViaje() {
        trabajar("Banner calcula el viaje en el tiempo", 1000);
        return "ruta temporal";
    }

    /** Tony fabrica los trajes cuánticos. Tarda 1,5 s. */
    public static String fabricarTrajes() {
        trabajar("Tony fabrica los trajes cuánticos", 1500);
        return "trajes cuánticos";
    }

    /** Rocket construye el guantelete. Tarda 3 s. */
    public static String construirGuantelete() {
        trabajar("Rocket construye el guantelete", 3000);
        return "guantelete";
    }

    /** El equipo recupera las gemas. Necesita la ruta del viaje y los trajes. Tarda 2 s. */
    public static String recuperarGemas(String viaje, String trajes) {
        comprobar(viaje, "la ruta del viaje");
        comprobar(trajes, "los trajes");
        trabajar("El equipo recupera las gemas (con " + viaje + " y " + trajes + ")", 2000);
        return "6 gemas";
    }

    /** Hulk chasquea los dedos. Necesita las gemas y el guantelete. Tarda 0,5 s. */
    public static String chasquear(String gemas, String guantelete) {
        comprobar(gemas, "las gemas");
        comprobar(guantelete, "el guantelete");
        trabajar("Hulk chasquea los dedos (con " + gemas + " y " + guantelete + ")", 500);
        return "¡Todos han vuelto!";
    }

    // ---------------------------------------------------------------------

    private static void trabajar(String tarea, long ms) {
        System.out.println(segundos() + " INICIO " + tarea);
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            System.out.println(segundos() + " INTERRUMPIDO " + tarea);
            return;
        }
        System.out.println(segundos() + " FIN    " + tarea);
    }

    private static void comprobar(String recurso, String descripcion) {
        if (recurso == null) {
            throw new IllegalStateException("¡Falta " + descripcion
                    + "! Esta misión ha empezado antes de que terminara aquella de la que depende");
        }
    }

    private static String segundos() {
        return String.format("[%4.1f s]", (System.currentTimeMillis() - INICIO) / 1000.0);
    }
}
