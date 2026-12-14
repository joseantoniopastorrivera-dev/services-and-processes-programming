/*
 * UT2 · Relación de ejercicios · Ejercicio 7.5 – La montaña rusa
 *
 * 12 pasajeros y un vagón de 4 plazas: 3 vueltas.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque7.atraccion;

public class Feria {

    public static void main(String[] args) throws InterruptedException {
        String[] nombres = {"Ana", "Bea", "Carlos", "David", "Elena", "Fran",
                "Gema", "Hugo", "Irene", "Jorge", "Lara", "Mario"};
        Atraccion atraccion = new Atraccion();
        Vagon vagon = new Vagon(atraccion, nombres.length / Atraccion.CAPACIDAD);
        Pasajero[] pasajeros = new Pasajero[nombres.length];

        vagon.start();
        for (int i = 0; i < pasajeros.length; i++) {
            pasajeros[i] = new Pasajero(nombres[i], atraccion);
            pasajeros[i].start();
        }
        for (Pasajero p : pasajeros) {
            p.join();
        }
        vagon.join();
        System.out.println("Atracción cerrada. Errores (subir con el vagón en marcha): " + atraccion.getErrores());
    }
}
