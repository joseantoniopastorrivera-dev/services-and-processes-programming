/*
 * UT2 · Relación de ejercicios · Ejercicio 6.5 – La pizarra
 *
 * 6 alumnos leen y 1 profesor escribe, con las dos pizarras.
 *
 * YA ESTÁ HECHA: no hace falta modificarla.
 */
package bloque6.pizarra;

public class Clase {

    static void probar(String titulo, Pizarra pizarra) throws InterruptedException {
        System.out.println("--- " + titulo + " ---");
        long inicio = System.currentTimeMillis();
        Alumno[] alumnos = new Alumno[6];
        for (int i = 0; i < alumnos.length; i++) {
            alumnos[i] = new Alumno("Alumno" + (i + 1), pizarra);
            alumnos[i].start();
        }
        Profesor profesor = new Profesor(pizarra);
        profesor.start();
        for (Alumno a : alumnos) {
            a.join();
        }
        profesor.join();
        System.out.println("Máximo de alumnos leyendo a la vez: " + pizarra.getMaxLectores());
        System.out.println("Errores (leer y escribir a la vez): " + pizarra.getErrores());
        System.out.println("Espera máxima del profesor: " + profesor.getEsperaMaxima() + " ms");
        System.out.println("Tiempo total: " + (System.currentTimeMillis() - inicio) + " ms");
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        probar("Preferencia para los alumnos", new Pizarra());
        probar("Preferencia para el profesor", new PizarraTurnoProfesor());
    }
}
