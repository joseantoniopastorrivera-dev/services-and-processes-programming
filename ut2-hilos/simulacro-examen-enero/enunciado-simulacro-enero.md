# Simulacro de examen UT2 (hilos) · enero · PSP

> Sigue el **reparto que ha anunciado la profesora** para el examen de la vuelta de vacaciones: un ejercicio de `wait()`/`notifyAll()` (3,5), uno de semáforos (3,5) y uno de hilos con tres casos, sincronización, dependencias y paralelización (3).
> **Cómo hacerlo:** en el PC, **sin mirar nada**. Copia [`ut2-simulacro-enero-alumno/`](ut2-simulacro-enero-alumno/) a otra carpeta, ábrela en IntelliJ y completa los `// TODO`. Al terminar, compara con [`solucion/`](solucion/) y con las [soluciones](#soluciones) del final.
> El simulacro de diciembre ([`../simulacro-examen/`](../simulacro-examen/)) sigue sirviendo para repasar el E3: su C1 es otro caso de dependencias y su C3 otro de sincronización.

## Índice

- [Normas y puntuación](#normas-y-puntuación)
- [E1 · Pastelería con wait/notifyAll (3,5 puntos)](#e1--pastelería-con-waitnotifyall-35-puntos)
- [E2 · ITV con semáforos (3,5 puntos)](#e2--itv-con-semáforos-35-puntos)
- [E3 · Tres casos de hilos (3 puntos)](#e3--tres-casos-de-hilos-3-puntos)
- [Soluciones](#soluciones)
- [Errores típicos](#errores-típicos)

---

## Normas y puntuación

| Ejercicio | Puntos | Qué se practica |
| --- | --- | --- |
| **E1** · Pastelería | 3,5 | Monitor: `synchronized`, `wait()` en `while`, `notifyAll()`, terminar a los que esperan |
| **E2** · ITV | 3,5 | `Semaphore`: recurso limitado, exclusión mutua, señal de arranque, `release()` en `finally` |
| **E3** · Hilos | 3 | E3.1 sincronización · E3.2 dependencias con `join()` · E3.3 paralelización |
| **Total** | **10** | |

- **Proyecto de partida:** `UT2_Simulacro_Enero` (carpeta `ut2-simulacro-enero-alumno/`), paquetes `PSP.e1`, `PSP.e2` y `PSP.e3.*`. Las clases `Cliente` y `Encargado` **ya están hechas y no se modifican**. Compila en la carpeta `bin`.
- **Criterios:** compila y se ejecuta · cumple los requisitos · código claro y comentado · mensajes claros y manejo de errores.
- **Entrega:** `Apellidos_Nombre.zip` **sin la carpeta `bin`**, con tu nombre en la cabecera de cada clase.
- **Tiempo orientativo:** 2 h 30 min. Sin Internet, sin IA y sin apuntes.

---

## E1 · Pastelería con wait/notifyAll (3,5 puntos)

Dos pasteleros dejan pasteles en un **mostrador de capacidad limitada** y diez clientes los compran. El *Pastelero 1* hace 4 pasteles de **chocolate** y el *Pastelero 2*, 4 de **fresa**. Los clientes impares quieren chocolate y los pares fresa (5 y 5), así que **dos clientes se quedarán sin pastel** y no pueden quedarse esperando para siempre.

En este ejercicio **solo** se puede usar `synchronized`, `wait()` y `notifyAll()` (nada de `java.util.concurrent`).

**E1.1 · `Mostrador` (1,5 puntos).** Objeto compartido:

- `Mostrador(int capacidad)`.
- `void colocar(String pastelero, String tipo)`: si el mostrador está lleno, **espera**. Después añade el pastel y muestra `<pastelero> coloca un pastel de <tipo> (en mostrador: <n>)`.
- `boolean comprar(String cliente, String tipo)`: **espera mientras no haya un pastel de ese tipo y la pastelería siga abierta**. Si hay, lo quita, muestra `<cliente> compra un pastel de <tipo> (en mostrador: <n>)` y devuelve `true`. Si ha salido de la espera porque han cerrado, muestra `<cliente> se va sin pastel de <tipo>: la pastelería ha cerrado` y devuelve `false`.
- `void cerrar()`: marca la pastelería como cerrada, muestra `La pastelería cierra: no se harán más pasteles` y **despierta a todos** los que esperan.
- `int getVendidos()`: pasteles vendidos.

**E1.2 · `Pastelero` (0,75 puntos).** `Runnable` con constructor `Pastelero(String nombre, String tipo, int cantidad, Mostrador mostrador)`. Hace cada pastel en un tiempo aleatorio de 200 a 500 ms y lo coloca. Al acabar muestra `<nombre> termina su turno`. Si le interrumpen, muestra `<nombre> interrumpido: deja de hacer pasteles` y termina.

**E1.3 · `Pasteleria` (0,75 puntos).** Programa principal.

1. Recibe un argumento: la capacidad del mostrador (de 1 a 10). Si falta, sobra o no es válido, muestra `Uso: Pasteleria <capacidad>   (capacidad entre 1 y 10)` por la **salida de error** y termina con **código 1**.
2. Muestra `Abre la pastelería (mostrador para <c> pasteles)`, crea los 2 pasteleros y los 10 clientes (`Cliente 1`…`Cliente 10`) y arranca todos los hilos.
3. **Espera a los pasteleros, cierra el mostrador y espera a los clientes**, en ese orden.
4. Muestra `RESUMEN`, `Pasteles vendidos: <n>` y `Clientes sin pastel: <n>`.

**E1.4 · Reflexión (0,5 puntos).** En un comentario al principio de `Pasteleria`, explica en 5-10 líneas por qué la espera va en un `while` y no en un `if`, por qué `notifyAll()` y no `notify()`, y qué pasaría si `main` no llamara a `cerrar()`.

**Ejemplo de ejecución** (`Pasteleria 3`; el orden cambia en cada ejecución, el resumen no):

```text
Abre la pastelería (mostrador para 3 pasteles)
Cliente 5 llega y quiere un pastel de chocolate
Cliente 6 llega y quiere un pastel de fresa
Pastelero 1 coloca un pastel de chocolate (en mostrador: 1)
Cliente 5 compra un pastel de chocolate (en mostrador: 0)
Cliente 3 llega y quiere un pastel de chocolate
Pastelero 2 coloca un pastel de fresa (en mostrador: 1)
Cliente 6 compra un pastel de fresa (en mostrador: 0)
...
Pastelero 2 termina su turno
Pastelero 1 coloca un pastel de chocolate (en mostrador: 1)
Pastelero 1 termina su turno
La pastelería cierra: no se harán más pasteles
Cliente 10 se va sin pastel de fresa: la pastelería ha cerrado
Cliente 9 llega y quiere un pastel de chocolate
Cliente 9 compra un pastel de chocolate (en mostrador: 0)
Cliente 7 llega y quiere un pastel de chocolate
Cliente 7 se va sin pastel de chocolate: la pastelería ha cerrado
RESUMEN
Pasteles vendidos: 8
Clientes sin pastel: 2
```

Fíjate en *Cliente 9*: llega **después** del cierre y aun así compra, porque quedaba un pastel de chocolate. El cierre no echa a nadie: solo evita que se espere algo que ya no va a llegar.

---

## E2 · ITV con semáforos (3,5 puntos)

Una estación de ITV tiene **N líneas de inspección**. Los coches llegan antes de que abra y esperan; cuando el encargado abre, van entrando, **como mucho N a la vez**, y por orden de llegada.

En este ejercicio **solo** se puede usar `java.util.concurrent.Semaphore` (nada de `synchronized`, `wait()` ni `notify()`).

**E2.1 · `Estacion` (1,5 puntos).** Objeto compartido con tres semáforos:

- `Estacion(int numLineas)`.
- `void abrir()`: muestra `El encargado abre la estación` y deja pasar a los coches.
- `void esperarApertura()`: el coche se queda bloqueado hasta que abran. **No se sabe cuántos coches llegarán**: la apertura tiene que dejar pasar a todos sin conocer ese número.
- `void entrar(String coche)`: ocupa una línea (si están todas ocupadas, espera). Muestra `<coche> entra en una línea (ocupadas: <x>/<N>)`.
- `void salir(String coche)`: muestra `<coche> pasa la ITV y sale (ocupadas: <x>/<N>)` y libera la línea.
- `int getMaxOcupadas()` (máximo de líneas ocupadas a la vez en toda la jornada) e `int getAtendidos()`.
- Los contadores los cambian varios hilos: protégelos con un semáforo de **exclusión mutua**.

**E2.2 · `Coche` (0,75 puntos).** `Runnable` con constructor `Coche(String nombre, Estacion estacion)`. Muestra `<nombre> llega a la ITV`, espera la apertura, entra, se inspecciona de 500 a 1500 ms y sale. **La línea se libera siempre**, aunque haya un error durante la inspección. Si le interrumpen, muestra `<nombre> interrumpido: se va sin pasar la ITV`.

**E2.3 · `ITV` (0,75 puntos).** Programa principal.

1. Recibe dos argumentos: número de coches (1 a 20) y de líneas (1 a 5). Si no son correctos, muestra `Uso: ITV <coches> <lineas>   (coches entre 1 y 20, líneas entre 1 y 5)` por la **salida de error** y termina con **código 1**.
2. Muestra `Jornada de ITV: <c> coches y <N> líneas`, lanza el encargado y los coches (`Coche 1`…) y espera a todos.
3. Muestra `RESUMEN`, `Coches atendidos: <a>/<c>` y `Máximo de líneas ocupadas a la vez: <m> (límite <N>) → CORRECTO` (o `INCORRECTO` si se ha pasado del límite).

**E2.4 · Reflexión (0,5 puntos).** En un comentario al principio de `ITV`, explica en 5-10 líneas por qué el `release()` de la línea va en un `finally`, qué diferencia hay entre usar un `Semaphore(1)` y `synchronized`, y para qué sirve crear el semáforo de líneas con `fair = true`.

**Ejemplo de ejecución** (`ITV 6 2`):

```text
Jornada de ITV: 6 coches y 2 líneas
El encargado prepara la estación...
Coche 2 llega a la ITV
Coche 1 llega a la ITV
Coche 3 llega a la ITV
Coche 4 llega a la ITV
Coche 5 llega a la ITV
Coche 6 llega a la ITV
El encargado abre la estación
Coche 2 entra en una línea (ocupadas: 1/2)
Coche 1 entra en una línea (ocupadas: 2/2)
Coche 1 pasa la ITV y sale (ocupadas: 1/2)
Coche 3 entra en una línea (ocupadas: 2/2)
Coche 2 pasa la ITV y sale (ocupadas: 1/2)
Coche 4 entra en una línea (ocupadas: 2/2)
Coche 3 pasa la ITV y sale (ocupadas: 1/2)
Coche 5 entra en una línea (ocupadas: 2/2)
Coche 4 pasa la ITV y sale (ocupadas: 1/2)
Coche 6 entra en una línea (ocupadas: 2/2)
Coche 5 pasa la ITV y sale (ocupadas: 1/2)
Coche 6 pasa la ITV y sale (ocupadas: 0/2)
RESUMEN
Coches atendidos: 6/6
Máximo de líneas ocupadas a la vez: 2 (límite 2) → CORRECTO
```

---

## E3 · Tres casos de hilos (3 puntos)

Tres programas cortos, uno por caso, de **1 punto** cada uno.

### E3.1 · Sincronización: el estadio (1 punto)

Cuatro puertas dejan entrar a 50 000 espectadores cada una, y cada entrada se anota en un `Marcador` compartido. El marcador lleva **dos cuentas** de las mismas entradas: una con un método `synchronized` (`sumarSeguro()`) y otra sin sincronizar (`sumarInseguro()`), para ver la diferencia.

- `Marcador`: `sumarSeguro()`, `sumarInseguro()`, `getSeguro()` y `getInseguro()`.
- `Puerta implements Runnable`, con `Puerta(int espectadores, Marcador marcador)`: por cada espectador llama a los dos métodos.
- `Estadio` (main): lanza las 4 puertas, espera a todas y muestra las dos cuentas comparadas con las 200 000 esperadas.

```text
Entradas esperadas: 200000
Sin sincronizar:    188701  → se han perdido entradas
Con synchronized:   200000  → CORRECTO
```

### E3.2 · Dependencias: la tortilla (1 punto)

Cada paso de la receta es un hilo que **no puede empezar hasta que terminen los pasos de los que depende**:

| Paso | Duración | Depende de |
| --- | --- | --- |
| Pelar las patatas | 800 ms | — |
| Batir los huevos | 400 ms | — |
| Freír las patatas | 1000 ms | Pelar |
| Mezclar patatas y huevo | 300 ms | Freír y Batir |
| Cuajar la tortilla | 600 ms | Mezclar |

- `Paso extends Thread`, con `Paso(String nombre, int ms, Thread... previos)`: espera con `join()` a sus pasos previos y muestra `[<t> ms] Empieza: <nombre>` y `[<t> ms] Termina: <nombre>` (milisegundos desde el inicio de la receta). Método `getMs()`.
- `Receta` (main): crea los pasos, los arranca, espera a que la tortilla esté lista y muestra `Tortilla lista. En secuencial serían <suma> ms`, con la suma calculada con `getMs()`.

```text
[   0 ms] Empieza: Pelar las patatas
[   1 ms] Empieza: Batir los huevos
[ 423 ms] Termina: Batir los huevos
[ 823 ms] Termina: Pelar las patatas
[ 823 ms] Empieza: Freír las patatas
[1824 ms] Termina: Freír las patatas
[1825 ms] Empieza: Mezclar patatas y huevo
[2125 ms] Termina: Mezclar patatas y huevo
[2126 ms] Empieza: Cuajar la tortilla
[2726 ms] Termina: Cuajar la tortilla
Tortilla lista. En secuencial serían 3100 ms
```

### E3.3 · Paralelización: contar primos (1 punto)

Cuenta los números primos de 1 a N repartiendo el rango en K tramos, un hilo por tramo.

- `ContadorPrimos implements Runnable`, con `ContadorPrimos(int desde, int hasta)`: cuenta los primos del tramo (ambos incluidos) y los devuelve con `getPrimos()`. Método estático `esPrimo(int n)`.
- `Primos` (main), con argumentos `N` (2 a 50 000 000) y `hilos` (1 a 16); si no son correctos, mensaje de uso por la salida de error y código 1. Reparte el rango (**el último tramo se queda con el resto** si N no es divisible entre K), arranca los K hilos, espera a todos y muestra la cuenta de cada tramo, el total con su tiempo y la comprobación con una cuenta en un solo hilo.

```text
Hilo 1 [1..500000]: 41538 primos
Hilo 2 [500001..1000000]: 36960 primos
Hilo 3 [1000001..1500000]: 35657 primos
Hilo 4 [1500001..2000000]: 34778 primos
Total con 4 hilos: 148933 primos en 145 ms
Secuencial: 148933 primos en 352 ms → CORRECTO
```

---

## Soluciones

> ⛔ **Para.** Si estás haciendo el simulacro, no sigas hasta terminar.

Código completo, con Javadoc y comentarios, en [`solucion/`](solucion/). Compilado con `--release 11` y probado así: E1 21 veces con capacidades 1, 3 y 5 (siempre 8 vendidos y 2 sin pastel, sin bloqueos), E2 15 veces con `8 3` (siempre 8/8 y máximo 3), el E3 varias veces y los tres casos de error con código 1.

### E1 · Pastelería

```java
public synchronized boolean comprar(String cliente, String tipo) throws InterruptedException {
    while (!pasteles.contains(tipo) && !cerrado) {   // espera: no hay de lo mío y siguen abiertos
        wait();
    }
    if (!pasteles.contains(tipo)) {                  // he salido porque han cerrado
        System.out.printf("%s se va sin pastel de %s: la pastelería ha cerrado%n", cliente, tipo);
        return false;
    }
    pasteles.remove(tipo);
    vendidos++;
    System.out.printf("%s compra un pastel de %s (en mostrador: %d)%n", cliente, tipo, pasteles.size());
    notifyAll();                                     // queda un hueco: despierta a los pasteleros
    return true;
}
```

- **La condición del `while` es lo que se espera, negado.** El cliente sigue esperando *mientras* no hay su pastel **y** siguen abiertos. Al salir, una de las dos ha cambiado: el `if` mira cuál.
- **`cerrar()` tiene que hacer `notifyAll()`**. Si solo pone `cerrado = true`, los clientes dormidos no se enteran (nadie los despierta) y el `join()` del `main` no acaba nunca.
- **El orden del `main` importa:** `join()` de los pasteleros → `cerrar()` → `join()` de los clientes. Si cierras antes de que terminen los pasteleros, echas a clientes que sí iban a recibir pastel; si esperas a los clientes antes de cerrar, el programa se bloquea.
- **`pasteles.remove(tipo)`** con un `String` llama a `remove(Object)` y quita **uno** de ese tipo. Con una `List<Integer>`, cuidado: `remove(3)` quitaría la posición 3.

### E2 · ITV

```java
private final Semaphore apertura = new Semaphore(0);   // cerrado: todos esperan
private final Semaphore lineas;                         // new Semaphore(numLineas, true)
private final Semaphore mutex = new Semaphore(1);       // exclusión mutua de los contadores

public void esperarApertura() throws InterruptedException {
    apertura.acquire();     // espero el permiso…
    apertura.release();     // …y lo devuelvo para el siguiente (torniquete)
}
```

```java
// En Coche.run()
estacion.esperarApertura();
estacion.entrar(nombre);              // lineas.acquire() + contadores dentro del mutex
try {
    Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1501));
} finally {
    estacion.salir(nombre);           // contadores dentro del mutex + lineas.release()
}
```

- **Tres semáforos, tres papeles:** `Semaphore(0)` para dar una **señal** (orden entre hilos), `Semaphore(N)` para un **recurso limitado** y `Semaphore(1)` como **cerrojo**.
- **El torniquete** resuelve «no se sabe cuántos coches llegarán». Con `apertura.release(numCoches)` habría que pasarle ese número a la estación; con el torniquete, un solo permiso va pasando de mano en mano.
- **El `try` empieza después del `acquire()`**, no antes: si el `acquire()` se interrumpe, el coche no tiene línea y no debe devolver ninguna (si lo hiciera, el semáforo tendría un permiso de más y entrarían N+1 coches).
- **El `mutex` también va con `try`/`finally`.** Un `Semaphore(1)` no se libera solo como `synchronized`: si salta una excepción entre `acquire()` y `release()`, nadie más entra nunca.

### E3 · Hilos

- **E3.1:** `inseguro++` son tres pasos (leer, sumar, escribir). Si dos puertas leen el mismo valor a la vez, las dos escriben el mismo número y **se pierde una entrada**. `synchronized` hace que solo una puerta a la vez ejecute `sumarSeguro()`. `volatile` **no** basta: da visibilidad, no atomicidad. Otra opción correcta es `AtomicInteger.incrementAndGet()`.
- **E3.2:** el `join()` va **dentro del `run()` del paso que depende**, no en el `main`; así pelar y batir van en paralelo y cada paso empieza en cuanto acaban **sus** previos. El `main` solo espera a *Cuajar*: si ha terminado el último, han terminado todos. Tiempo ≈ 2,7 s, el **camino crítico** pelar → freír → mezclar → cuajar, frente a 3,1 s en secuencial. Arranca los pasos en orden de dependencias: `join()` sobre un hilo que aún no ha hecho `start()` vuelve al instante sin esperar.
- **E3.3:** cada hilo escribe en **su propio** objeto `ContadorPrimos`, así que no hay nada compartido que proteger. El `main` lee `getPrimos()` **después** del `join()`, que garantiza que ve el valor final. Arranca **todos** los hilos y luego espera a todos: si haces `start()` y `join()` en el mismo bucle, cada hilo espera al anterior y vuelves a ir en secuencial. Los tramos no tardan lo mismo (los números grandes cuestan más de comprobar), por eso la mejora es algo menor que K.

---

## Errores típicos

| Síntoma | Causa | Arreglo |
| --- | --- | --- |
| `IllegalMonitorStateException` | `wait()` o `notifyAll()` fuera de un método o bloque `synchronized` del mismo objeto | Hacer el método `synchronized` |
| El programa no termina; dos clientes esperan para siempre | `cerrar()` no hace `notifyAll()`, o el `main` no lo llama | `cerrado = true; notifyAll();` y llamarlo tras el `join()` de los pasteleros |
| A veces se queda bloqueado con pasteles en el mostrador | `notify()` en lugar de `notifyAll()`: despierta a quien no le sirve y el aviso se pierde | `notifyAll()` |
| Se «vende» un pastel que no estaba (sube `vendidos` pero no baja el mostrador) o el mostrador pasa de su capacidad | `if` en lugar de `while` antes del `wait()` | `while (condición) wait();` |
| Solo entra el primer coche; los demás se quedan esperando la apertura | `apertura.acquire()` sin `release()` después: solo pasa el primero | Torniquete: `acquire()` y `release()` seguidos |
| Entran más coches que líneas | `release()` de una línea que no se había cogido (el `try` empieza antes del `acquire()`) | Poner el `acquire()` fuera del `try` |
| La estación se queda bloqueada tras un error | `release()` fuera del `finally` | `try { … } finally { salir(); }` |
| El total sincronizado sale menor que 200 000 | `synchronized` en el `run()` de `Puerta`: cada puerta bloquea **su propio** objeto, no el compartido | `synchronized` en el método del `Marcador` |
| La receta tarda 3,1 s o la tortilla se cuaja antes de freír | `join()` en el `main` tras cada `start()` (secuencial), o pasos arrancados en orden inverso | `join()` a los previos dentro del `run()`; arrancar en orden |
| El paralelo tarda lo mismo que el secuencial | `start()` y `join()` en el mismo bucle, o `run()` en lugar de `start()` | Dos bucles: primero todos los `start()`, luego todos los `join()` |
| Falta algún primo o sobra uno | Tramos mal calculados (el último no llega a N, o los tramos se solapan) | `desde = i*tramo + 1`, `hasta = (i == k-1) ? n : (i+1)*tramo` |
