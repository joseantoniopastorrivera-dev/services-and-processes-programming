# PSP · UT2 – Relación de ejercicios (bloques 5 a 7)

Proyecto de IntelliJ IDEA para resolver los ejercicios de `Ejercicios_UT2_bloques5-7.docx`: interbloqueo (bloque 5), productor-consumidor con `wait()`/`notify()`/`notifyAll()` (bloque 6), semáforos, grupos de hilos y sincronizadores (bloque 7).

## Abrir el proyecto

En IntelliJ: *File → Open…* y elige la carpeta `bloque5-7`. Necesitas Java 21 o superior. Si IntelliJ no encuentra el JDK, elígelo en *File → Project Structure → Project → SDK*.

## Cómo está organizado

Hay un paquete por ejercicio, con las clases ya creadas. Los métodos marcados con `// TODO` son los que tienes que programar; puedes añadir los atributos, métodos y clases que necesites. Las clases marcadas como **YA HECHA** no hace falta modificarlas.

| Ejercicio | Paquete | Clase con el `main` | Tienes que programar |
| --- | --- | --- | --- |
| 5.1 La copistería | `bloque5.copisteria` | `Copisteria`, `CopisteriaOrdenada`, `CopisteriaVigilada` (ya hechas) | `Empleado`, `EmpleadoOrdenado`, `Vigilante` (ampliación) |
| 5.2 El almacén robotizado | `bloque5.almacen` | `Almacen` (ya hecha) | `RobotPrudente` |
| 6.1 El buzón | `bloque6.buzon` | `Correo` (ya hecha) | `BuzonEsperaActiva`, `BuzonSincronizado`, `Cartero`, `Vecino` |
| 6.2 La cinta del sushi | `bloque6.sushi` | `Restaurante` | `Cinta`, `Cocinero`, `Cliente`, `Restaurante` |
| 6.3 Ping-pong | `bloque6.pingpong` | `Partido`, `PartidoTres` (ampliación) | `Mesa`, `Jugador`, `Partido`, `PartidoTres` |
| 6.4 La cadena de montaje | `bloque6.cadena` | `Fabrica` | `Bandeja`, `Cortadora`, `Pintor`, `Embalador`, `Fabrica` |
| 6.5 La pizarra | `bloque6.pizarra` | `Clase` (ya hecha) | `Pizarra`, `PizarraTurnoProfesor` (ampliación) |
| 7.1 Los probadores | `bloque7.probadores` | `Tienda` | `Cliente`, `Tienda` |
| 7.2 La impresora | `bloque7.impresora` | `Oficina` | `Impresora`, `Oficinista`, `Oficina` |
| 7.3 La cinta del sushi con semáforos | `bloque7.sushi` | `Restaurante` (ya hecha) | `CintaSemaforos`, `CintaCola` (ampliación) |
| 7.4 La receta | `bloque7.receta` | `Cocina` | `Tarea`, `Cocina`, `Comensal` (ampliación) |
| 7.5 La montaña rusa | `bloque7.atraccion` | `Feria` (ya hecha) | `Atraccion` |
| 7.6 La corrección de exámenes | `bloque7.examenes` | `Corrector` | `Correccion`, `Corrector` |
| 7.7 La carrera | `bloque7.carrera` | `Carrera` | `Clasificacion`, `Corredor`, `Carrera` |
| 7.8 La excursión | `bloque7.excursion` | `Excursion` (ya hecha) | `Recuento`, `Senderista` |

Mientras no completes los `// TODO`, los programas que ya están hechos no funcionarán bien (algunos se quedarán esperando para siempre, y `Copisteria` no termina a propósito): páralos con el botón rojo de IntelliJ.

Ejecuta cada programa **varias veces**: con hilos, que salga bien una vez no demuestra que esté bien.
