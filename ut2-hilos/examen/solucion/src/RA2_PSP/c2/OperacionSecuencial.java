package RA2_PSP.c2;

/**
 * Versión secuencial de la Operación Guantelete (YA HECHA, no hay que modificarla).
 *
 * Las misiones se hacen una detrás de otra: tarda la suma de todas (unos 8 s).
 */
public class OperacionSecuencial {

    public static void main(String[] args) {
        long inicio = System.currentTimeMillis();

        String viaje = Laboratorio.calcularViaje();
        String trajes = Laboratorio.fabricarTrajes();
        String guantelete = Laboratorio.construirGuantelete();
        String gemas = Laboratorio.recuperarGemas(viaje, trajes);
        String resultado = Laboratorio.chasquear(gemas, guantelete);

        System.out.println(resultado);
        System.out.println("Tiempo secuencial: " + (System.currentTimeMillis() - inicio) + " ms");
    }
}
