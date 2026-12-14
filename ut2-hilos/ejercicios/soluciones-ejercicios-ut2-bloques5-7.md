# UT2 · Soluciones de la relación de ejercicios (bloques 5 a 7)

> Enunciado: [`ejercicios-ut2-bloques5-7.pdf`](ejercicios-ut2-bloques5-7.pdf) · Proyecto de la profesora, sin tocar: [`bloque5-7/`](bloque5-7/) · **Soluciones:** [`../soluciones/bloque5-7/`](../soluciones/bloque5-7/)
>
> Cada clase resuelta lleva su explicación en los comentarios. Aquí están las **respuestas a las preguntas** de cada ejercicio, con **salidas reales** de las dos plataformas (14/12/2026): Windows 11 con JDK 25 compilando para Java 17, y Linux (contenedor `eclipse-temurin:21-jdk`, OpenJDK 21, kernel 6.18 de WSL2). Cada programa se ejecutó **dos veces** en cada sistema.

## Índice

- [0. Linux y Windows: compilar y ejecutar](#0-linux-y-windows-compilar-y-ejecutar)
- [Bloque 5 · Interbloqueo e inanición](#bloque-5--interbloqueo-e-inanición): [5.1 Copistería](#51--la-copistería) · [5.2 Almacén](#52--el-almacén-robotizado)
- [Bloque 6 · wait(), notify() y notifyAll()](#bloque-6--wait-notify-y-notifyall): [6.1 Buzón](#61--el-buzón) · [6.2 Sushi](#62--la-cinta-del-sushi) · [6.3 Ping-pong](#63--ping-pong) · [6.4 Cadena](#64--la-cadena-de-montaje) · [6.5 Pizarra](#65--la-pizarra)
- [Bloque 7 · Semáforos](#bloque-7--semáforos): [7.1 Probadores](#71--los-probadores) · [7.2 Impresora](#72--la-impresora) · [7.3 Sushi con semáforos](#73--la-cinta-del-sushi-con-semáforos) · [7.4 Receta](#74--la-receta) · [7.5 Montaña rusa](#75--la-montaña-rusa)
- [Bloque 7 · Grupos de hilos y sincronizadores](#bloque-7--grupos-de-hilos-y-sincronizadores): [7.6 Exámenes](#76--la-corrección-de-exámenes) · [7.7 Carrera](#77--la-carrera) · [7.8 Excursión](#78--la-excursión)

## 0. Linux y Windows: compilar y ejecutar

**El código es el mismo en los dos sistemas**: `Thread`, `synchronized`, `wait()`, `Semaphore`, `CountDownLatch`… los gestiona la JVM. Solo cambian la forma de compilar y algunos números (tiempos, reintentos).

**Con IntelliJ** (igual en los dos): *File → Open…* → carpeta `soluciones/bloque5-7` → botón ▶ junto al `main`.

**Desde la terminal**, dentro de `soluciones/bloque5-7/`:

| | Linux (examen) | Windows (casa, PowerShell) |
| --- | --- | --- |
| Compilar todo | `javac -d out $(find src -name '*.java')` | `javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName` |
| Ejecutar uno | `java -cp out bloque6.sushi.Restaurante` | `java -cp out bloque6.sushi.Restaurante` |
| Volcado de hilos de un programa colgado | `jps -l` y después `jstack <pid>` | `jps -l` y después `jstack <pid>` (o el botón de volcado de IntelliJ) |
| Parar un programa colgado | `Ctrl+C` o `kill <pid>` | `Ctrl+C` o `taskkill /PID <pid> /F` |

- En Windows hace falta `-encoding UTF-8` por las tildes. Si salen mal en la consola, ejecuta con `java -Dstdout.encoding=UTF-8 -cp out …`.
- En el portátil, el `java` del PATH es Java 8: ejecuta con el del JDK 25 (`& "C:\Program Files\Java\jdk-25\bin\java.exe" …`) o desde IntelliJ.
- Las salidas de Windows usan coma decimal (`5,6 s`) y las de Linux, punto (`5.6 s`): depende del idioma del sistema, no del código.

### Comprobado en los dos sistemas

| Programa | Windows (2 ejecuciones) | Linux (2 ejecuciones) |
| --- | --- | --- |
| 5.1 `Copisteria` | Se bloquea tras «Ana coge el escáner» y «Bruno coge la impresora» | Igual |
| 5.1 `CopisteriaOrdenada` | `Copias: Ana 5, Bruno 5` | Igual |
| 5.1 `CopisteriaVigilada` | Detecta el interbloqueo al segundo | Igual |
| 5.2 `Almacen` | `lock()`: 0 movimientos · `tryLock` + azar: 1.721 / 1.641 ms · sin azar: livelock | `lock()`: 0 · azar: 1.674 / 1.589 ms · sin azar: livelock |
| 6.1 `Correo` | Activa: 273.787.600 / 268.581.862 vueltas · `wait()`: 9 / 8 | Activa: 308.214.280 / 300.291.739 · `wait()`: 9 / 9 |
| 6.2 `Restaurante` | 24 de 24, cinta vacía (OK) | Igual |
| 6.2 `RestauranteMal` | `if`: 14 y 17 comidos de 24 (FALLO) · `notify()`: OK | `if`: 14 y 17 de 24 · `notify()`: OK |
| 6.3 `Partido` / `PartidoTres` | 20 golpes alternos · 3 con `notify()`: una vez **termina** y otra se atasca tras 1 golpe | 20 golpes · 3 con `notify()`: se atasca las dos veces |
| 6.4 `Fabrica` | 1 pintor 3,78 s · 2: 2,06 s · 4: 1,56 s | 3,78 s · 2,05 s · 1,55 s |
| 6.5 `Clase` | Profesor espera 2.265 / 2.310 ms → con turno, 360 / 341 ms · 0 errores | 2.391 / 2.425 ms → 369 / 323 ms · 0 errores |
| 7.1 `Tienda` | Máximo 3, permisos al final 3 | Igual |
| 7.1 `PermisosDeMas` | `Permisos: 4` | Igual |
| 7.2 `Oficina` | Sin control ~415 ms (mezcladas) · semáforo ~1.220 ms · impacientes: 3 sin imprimir | ~440 ms · ~1.235 ms · 3 sin imprimir |
| 7.3 `Restaurante` / `RestauranteMal` | 24 de 24 con semáforos y con cola · mutex primero: bloqueados | Igual |
| 7.4 `Cocina` | 5.546 / 5.553 ms, los 3 comensales se sirven | 5.561 / 5.573 ms |
| 7.5 `Feria` | 3 vueltas de 4, 0 errores | Igual |
| 7.6 `Corrector` | 1 hilo ~7,6 s · 4: ~2 s · 8: ~1,1 s · 40: ~0,3 s · siempre 39 corregidas, 23 aprobadas, media 5,23 | Mismos resultados, tiempos parecidos |
| 7.7 `Carrera` | Meta cerrada, falta 1 (Fran), clasificación de 5 | Igual |
| 7.8 `Excursion` | 3 anuncios de etapa · con Leo: barrera rota y excursión suspendida | Igual |

**Diferencia entre sistemas:** ninguna de comportamiento. Lo único que cambia es lo que depende del reparto de la CPU: el número de vueltas de la espera activa, los reintentos de los robots y si `notify()` con tres jugadores tiene la suerte de despertar al hilo correcto.

---

## Bloque 5 · Interbloqueo e inanición

### 5.1 · La copistería

**Código:** [`bloque5/copisteria`](../soluciones/bloque5-7/src/bloque5/copisteria/). `Empleado.run()` anida `synchronized (primero)` y `synchronized (segundo)`. `EmpleadoOrdenado` pasa a `super()` primero el recurso de `getOrden()` menor. `Vigilante` usa `ThreadMXBean`.

Salida de `Copisteria`, que no termina, y final del volcado (`jstack`, Windows):

```text
Bruno coge la impresora (copia 1)
Ana coge el escáner (copia 1)

Found one Java-level deadlock:
=============================
"Ana":
  waiting to lock monitor 0x000001c5fa1f52f0 (object 0x000000071221f228, a bloque5.copisteria.Recurso),
  which is held by "Bruno"

"Bruno":
  waiting to lock monitor 0x000001c5fa1e6730 (object 0x000000071221f1d8, a bloque5.copisteria.Recurso),
  which is held by "Ana"

Java stack information for the threads listed above:
===================================================
"Ana":
        at bloque5.copisteria.Empleado.run(Empleado.java:36)
        - waiting to lock <0x000000071221f228> (a bloque5.copisteria.Recurso)
        - locked <0x000000071221f1d8> (a bloque5.copisteria.Recurso)
"Bruno":
        at bloque5.copisteria.Empleado.run(Empleado.java:36)
        - waiting to lock <0x000000071221f1d8> (a bloque5.copisteria.Recurso)
        - locked <0x000000071221f228> (a bloque5.copisteria.Recurso)

Found 1 deadlock.
```

Ampliación, `CopisteriaVigilada`:

```text
¡INTERBLOQUEO! Hilos bloqueados: 2
  Ana (BLOCKED) espera la impresora, que tiene Bruno
  Bruno (BLOCKED) espera el escáner, que tiene Ana
Nadie soltará nada: hay que parar el programa.
```

1. **¿Termina siempre? ¿Cuándo se bloquea?** No: en las 4 ejecuciones se bloqueó en la **primera copia**. Ana coge el escáner y Bruno la impresora a la vez; los dos preparan el original 50 ms **sin soltar** lo que tienen, y al pedir el segundo recurso cada uno espera al otro. Podría terminar si uno hiciera sus copias antes de que el otro empezara, pero con 50 ms de preparación eso no pasa nunca en la práctica. Que no se vea no significa que no pueda ocurrir: el fallo depende del reparto de la CPU.
2. **¿Qué dice el volcado?** Que hay **un interbloqueo**: Ana tiene el monitor `…1d8` (el escáner) y espera el `…228` (la impresora); Bruno, al revés. Los dos están en estado **`BLOCKED` (on object monitor)**, esperando entrar en un `synchronized`. No gastan CPU, pero tampoco despertarán nunca.
3. **Condiciones de Coffman.** (1) **Exclusión mutua**: un recurso lo usa uno solo. (2) **Retención y espera**: se espera el segundo sin soltar el primero. (3) **No apropiación**: nadie puede quitarle el recurso a otro. (4) **Espera circular**: Ana espera a Bruno y Bruno a Ana. La corrección rompe la **espera circular**: si todos piden los recursos en el mismo orden global, nadie puede tener el «mayor» y esperar el «menor».
4. **¿Por qué en `EmpleadoOrdenado` da igual el orden del constructor?** Porque no lo usa: compara `getOrden()` y pasa a `super()` siempre el menor como `primero`. Bruno recibe `(impresora, escáner)` pero acaba cogiendo antes el escáner, igual que Ana. Es el mismo truco de `Cuenta` en el banco del 4.4.

### 5.2 · El almacén robotizado

**Código:** [`bloque5/almacen/RobotPrudente.java`](../soluciones/bloque5-7/src/bloque5/almacen/RobotPrudente.java). `tryLock(50, ms)` para cada estantería; si falla la segunda, el `finally` suelta la primera, suma un reintento, espera 0-50 ms al azar y vuelve al `while`.

```text
--- lock() ---
  R1: 0 movimientos, 0 reintentos
  R2: 0 movimientos, 0 reintentos
  R3: 0 movimientos, 0 reintentos
No terminan: están bloqueados esperando (interbloqueo)

--- tryLock + espera al azar ---
  R1: 10 movimientos, 10 reintentos
  R2: 10 movimientos, 11 reintentos
  R3: 10 movimientos, 11 reintentos
Terminado en 1721 ms

--- tryLock sin espera al azar ---
  R1: 1 movimientos, 39 reintentos
  R2: 1 movimientos, 40 reintentos
  R3: 3 movimientos, 37 reintentos
No terminan: no paran de reintentar, pero no avanzan (livelock)
```

1. **¿Qué pasa con `lock()`?** Interbloqueo en el primer movimiento: cada robot coge su origen y espera su destino, que es el origen de otro. Es un **ciclo de tres**:

   ```text
   R1 tiene A ──espera B──► R2 tiene B ──espera C──► R3 tiene C ──espera A──► R1
   ```

2. **¿Qué condición rompe `tryLock` con tiempo?** La **retención y espera**: si a los 50 ms no consigue la segunda estantería, el robot **suelta la primera**. Ya nadie espera para siempre con algo cogido. (Aquí no vale ordenar porque el enunciado lo prohíbe: es el ejercicio de la otra técnica.)
3. **¿Por qué el `unlock()` va en un `finally`?** Para que la estantería se suelte **siempre**: al terminar bien, al fallar el `tryLock` de la segunda o si salta una `InterruptedException` en el `sleep`. Si un robot se quedara una estantería al reintentar, los otros dos no podrían cogerla nunca y volvería el interbloqueo, ahora con reintentos infinitos. Además, como `ReentrantLock` es reentrante, al volver a hacer `tryLock` el mismo robot sumaría un segundo nivel de bloqueo que nunca soltaría del todo.
4. **Ampliación: sin la espera al azar.** No terminan en 3 s: hacen unos 40 reintentos cada uno y solo 1-3 movimientos. **No es un interbloqueo**: los hilos no están parados (estado `TIMED_WAITING`/`RUNNABLE`, sueltan y vuelven a coger), pero se estorban de forma simétrica y **apenas avanzan** (1-3 movimientos de 10 en 3 s). Es un **livelock** (bloqueo activo): como dos personas que se apartan a la vez hacia el mismo lado en un pasillo. La espera al azar rompe la simetría: uno reintenta antes y consigue las dos.

---

## Bloque 6 · wait(), notify() y notifyAll()

### 6.1 · El buzón

**Código:** [`bloque6/buzon`](../soluciones/bloque5-7/src/bloque6/buzon/). `BuzonEsperaActiva` da vueltas en un `while` sobre un atributo `volatile`; `BuzonSincronizado` usa el esquema `while (...) wait();` + `notifyAll()`. `WaitSinSynchronized` es la copia «mal a propósito» de la pregunta 3.

```text
--- Espera activa ---
Espera activa: 1063 ms, esperas: 273787600

--- wait() / notifyAll() ---
wait() / notifyAll(): 1063 ms, esperas: 9
```

1. **Comparación.** Tardan **lo mismo** (~1.060 ms: 10 cartas × 100 ms de lectura, porque el vecino es el más lento). Pero la espera activa da **más de 270 millones de vueltas** en vacío, y `wait()` se despierta solo **8 o 9 veces**. Lo malo de la espera activa es que **gasta un núcleo entero al 100 %** sin hacer nada útil, quitándoselo a otros hilos y programas. Con `wait()` el hilo duerme y no consume CPU hasta que lo avisan.
2. **¿Por qué `volatile`?** Sin `volatile`, cada hilo puede trabajar con una **copia en caché** del atributo, y el compilador JIT puede «sacar» la lectura fuera del bucle. El vecino podría no ver nunca la carta que deja el cartero y quedarse en un bucle infinito. `volatile` obliga a leer y escribir siempre en memoria principal (visibilidad). En `BuzonSincronizado` no hace falta, porque entrar y salir de `synchronized` ya garantiza la visibilidad.
3. **`wait()` fuera de `synchronized`.**

   ```text
   Excepción: java.lang.IllegalMonitorStateException: current thread is not owner
   ```

   `wait()` **suelta el cerrojo** del objeto y duerme; para soltarlo, el hilo tiene que **tenerlo**. Además, la comprobación de la condición y el `wait()` tienen que ser atómicos: si no, el aviso podría llegar entre los dos y perderse. Java lo impone lanzando la excepción.
4. **¿Tiene el cerrojo mientras duerme?** **No**: `wait()` lo suelta al dormirse y lo **vuelve a coger** antes de regresar. Si lo conservara, el otro hilo no podría entrar en `dejar()` ni en `recoger()` para cambiar el estado y avisar: los dos se quedarían bloqueados para siempre (interbloqueo).

### 6.2 · La cinta del sushi

**Código:** [`bloque6/sushi`](../soluciones/bloque5-7/src/bloque6/sushi/). `Cinta` es un buffer circular (`platos[5]`, `entrada`, `salida`, `cuantos`). `Restaurante` comprueba el resultado; `CintaConIf`, `CintaConNotify` y `RestauranteMal` son las copias «mal a propósito».

```text
        (cinta llena: Yuki espera)
[####.] 4/5  Luis coge H10
[#####] 5/5  Yuki pone Y12
[####.] 4/5  Marta coge Y10
[###..] 3/5  Ana coge H11
[##...] 2/5  Luis coge Y11
[#....] 1/5  Marta coge H12
[.....] 0/5  Ana coge Y12
Preparados: 24 · comidos: 24 · quedan en la cinta: 0
OK: se han comido todos los platos y la cinta ha quedado vacía
```

1. **¿Cuándo espera cada uno?** El cocinero, cuando la cinta está **llena** (`cuantos == 5`); el cliente, cuando está **vacía** (`cuantos == 0`). Se ve en la salida con las líneas `(cinta llena: Yuki espera)`. Los cocineros esperan mucho más: producen unos 20 platos por segundo entre los dos y los clientes solo comen unos 9. Los clientes solo esperan al principio, cuando todavía no hay platos.
2. **`if` en vez de `while`** (`RestauranteMal`, falló en las 4 ejecuciones):

   ```text
   [.....] -1/5  Luis coge null
   [#####] 6/5  Yuki pone Y6
   [#####] 6/5  Yuki pone Y7
   Preparados: 24 · comidos: 14 · quedan en la cinta: 0
   ¡FALLO! Los platos no cuadran
   ```

   `notifyAll()` despierta a **todos** los que esperan, pero solo el primero encuentra lo que esperaba. Con `if`, los demás **no vuelven a comprobar** la condición al despertar: un cliente coge de una cinta vacía (`null`, −1 platos) y un cocinero pone en una cinta llena (6/5), **pisando** un plato que nadie se ha comido. Además, Java permite **despertares espurios**: `wait()` puede volver sin que nadie haya avisado. Por eso siempre `while`.
3. **`notify()` en vez de `notifyAll()`.** En las pruebas salió bien, pero puede fallar. Cocineros y clientes esperan en el **mismo objeto** (la cinta). `notify()` despierta a **uno cualquiera**: si un cocinero que acaba de poner despierta a **otro cocinero** (que vuelve a dormirse porque sigue llena) en vez de a un cliente, el aviso se pierde. Puede llegarse a que todos duerman esperando un aviso que nadie dará. `notify()` solo es seguro cuando todos los que esperan esperan **lo mismo** y cualquiera puede seguir.
4. **¿Por qué el recuento final no necesita `synchronized`?** Cada `comidos` lo escribe **un solo hilo** (su cliente), así que no hay carrera. Y el main lo lee **después de `join()`**, que garantiza que ve todo lo que hizo el hilo terminado (relación *happens-before*). Ojo: eso vale si el hilo **ha terminado**. `Restaurante` espera con tiempo límite para las copias que se bloquean, y en ese caso (`¡FALLO!`) el recuento de un cliente vivo puede estar desactualizado.

### 6.3 · Ping-pong

**Código:** [`bloque6/pingpong`](../soluciones/bloque5-7/src/bloque6/pingpong/). `Mesa` guarda `turno` y `jugadores`; `esperarTurno(yo)` hace `while (turno != yo) wait();` y `pasarTurno()` hace `turno = (turno + 1) % jugadores; notifyAll();`.

```text
PING PONG PING PONG PING PONG PING PONG PING PONG PING PONG PING PONG PING PONG PING PONG PING PONG
Golpes: 20

--- 3 jugadores con notifyAll() ---
TIC TAC TOC TIC TAC TOC ... (30 golpes)
Terminado: 30 de 30 golpes

--- 3 jugadores con notify() ---
TIC
¡ATASCADO! Todos dormidos tras 1 de 30 golpes

--- 2 jugadores con notify() ---
PING PONG PING PONG ... (20 golpes)
Terminado: 20 de 20 golpes
```

1. **¿Por qué no basta un `sleep()`?** `sleep()` no garantiza ningún orden: el planificador puede retrasar un hilo más de lo previsto (carga del sistema, más hilos que núcleos), y el orden saldría bien casi siempre, pero no siempre. Además, haría el programa lento a propósito. Con un **turno compartido** el orden está garantizado por la lógica, no por el reloj.
2. **¿Qué guarda la mesa?** De quién es el **turno** (0, 1, 2…) y **cuántos jugadores** hay. `pasarTurno()` hace `turno = (turno + 1) % jugadores`: el módulo vuelve a 0 después del último, así que sirve para 2, 3 o N jugadores sin cambiar `Jugador`. Y avisa con `notifyAll()` porque solo uno de los que esperan es el del turno.
3. **Ampliación: `notify()` con tres y con dos.** Con **tres**, TIC pasa el turno a TAC, pero `notify()` despierta a uno cualquiera: si despierta a TOC, este ve que no es su turno y vuelve a dormirse, y TAC no se entera nunca. Todos acaban en `wait()`: se atascó tras 1 golpe en 3 de 4 ejecuciones (en Windows, una vez tuvo suerte y terminó). Con **dos** funciona siempre: cuando PING avisa, el único que puede estar esperando es PONG, que es justo aquel a quien le toca.

### 6.4 · La cadena de montaje

**Código:** [`bloque6/cadena`](../soluciones/bloque5-7/src/bloque6/cadena/). Dos `Bandeja` (cola `ArrayDeque` de 3, con `wait()`/`notifyAll()`). La `Cortadora` manda una marca `Bandeja.FIN` por pintor; cada `Pintor` la reenvía al embalador y termina; el `Embalador` termina al recibir tantas marcas como pintores.

```text
1 pintor(es): 3782 ms · embaladas 12: [P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12]
2 pintor(es): 2056 ms · embaladas 12: [P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12]
4 pintor(es): 1560 ms · embaladas 12: [P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12]
```

1. **¿Cómo se enteran de que no hay más piezas?** Por una **marca de fin** (*poison pill*) que viaja por la bandeja como si fuera una pieza. Hacen falta **tantas marcas como pintores**: cada pintor se queda con la que coge y termina, así que con una sola marca y 4 pintores terminaría uno y los otros tres esperarían para siempre en `coger()`. Cada pintor reenvía su marca, y el embalador cuenta las que le llegan: cuando tiene una por pintor, sabe que no queda nadie trabajando. Así no hace falta `System.exit()` ni `interrupt()`, y nadie sabe de antemano cuántas piezas hay.
2. **Tiempos.** 1 pintor: **3,78 s** (pintar es el cuello de botella: 12 × 300 ms = 3,6 s). 2 pintores: **2,06 s** (6 piezas cada uno, 1,8 s). 4 pintores: **1,56 s**, no la mitad de 2,06. Ahora el cuello de botella es la **cortadora**: corta una pieza cada 100 ms (la última sale a los 1,2 s) y por muchos pintores que haya, no llegan piezas más deprisa. 1,2 s + 0,3 s de pintar la última + 0,05 s de embalarla = 1,55 s. Es la **ley de Amdahl** aplicada a una cadena: la etapa más lenta marca el ritmo.
3. **¿Salen en el mismo orden?** En las pruebas sí, porque todos los pintores tardan exactamente 300 ms y las piezas llegan de 100 en 100 ms. Pero **no está garantizado**: cada pintor deja su pieza cuando acaba, y si uno se retrasa (otro programa usa la CPU, o los tiempos fueran variables), una pieza posterior puede adelantarla. La bandeja es FIFO, pero varios consumidores en paralelo **no conservan el orden**.

### 6.5 · La pizarra

**Código:** [`bloque6/pizarra`](../soluciones/bloque5-7/src/bloque6/pizarra/). `Pizarra` cuenta `lectores` y `escribiendo`; `PizarraTurnoProfesor` añade `escritoresEsperando`.

```text
--- Preferencia para los alumnos ---
  Profesor escribe el apunte 1 tras esperar 2265 ms
  ...
Máximo de alumnos leyendo a la vez: 6
Errores (leer y escribir a la vez): 0
Espera máxima del profesor: 2265 ms

--- Preferencia para el profesor ---
  Profesor escribe el apunte 1 tras esperar 319 ms
  ...
Máximo de alumnos leyendo a la vez: 6
Errores (leer y escribir a la vez): 0
Espera máxima del profesor: 360 ms
```

1. **¿Por qué leer y escribir no van dentro de un método `synchronized`?** Porque `synchronized` deja entrar a **uno solo**: los alumnos leerían de uno en uno y se perdería lo que pide el enunciado, que **varios lean a la vez**. Por eso el cerrojo solo se usa para **decidir quién entra** (`empezarLeer`, `empezarEscribir`) y apuntarlo; la lectura en sí ocurre fuera, con el cerrojo libre.
2. **¿Cuánto espera el profesor en la primera versión?** **Más de 2,2 s** (entre 2.265 y 2.425 ms en las cuatro ejecuciones) para el primer apunte. Mientras quede **algún** alumno leyendo, el profesor no entra, y los alumnos se van turnando y nunca dejan la pizarra vacía; solo escribe cuando casi han terminado todos. Es **inanición** (*starvation*): el hilo no está bloqueado para siempre, pero otros le quitan el recurso una y otra vez.
3. **Ampliación.** Ahora espera **unos 320-370 ms**: lo justo para que acaben los alumnos que **ya estaban** leyendo (una lectura dura 200-400 ms). El inconveniente de dar **siempre** preferencia al escritor es el problema contrario: si hubiera muchos escritores seguidos, serían los **lectores** los que pasarían hambre. Las soluciones justas alternan (por ejemplo, un `ReentrantReadWriteLock` justo).

> **Límite de la comprobación «Errores»:** `anotar()`, que ya venía hecho, pone `escribiendoAhora = escribe` en cada llamada, también en las de los lectores. Por eso solo detecta que el profesor **empiece a escribir con alumnos dentro**; un alumno que empezara a leer durante una escritura no se contaría. El «0 errores» confirma la mitad del requisito; la otra mitad la garantiza el `while (escribiendo) wait();` de `empezarLeer()`.

---

## Bloque 7 · Semáforos

### 7.1 · Los probadores

**Código:** [`bloque7/probadores`](../soluciones/bloque5-7/src/bloque7/probadores/). `Semaphore(3)`: `acquire()` antes del `try`, `release()` en el `finally`. La ampliación es `new Semaphore(3, true)` (justo). `PermisosDeMas` es el programa de la pregunta 3.

```text
--- Ampliación: por orden de llegada ---
Cliente1 llega
Cliente1 entra en un probador  (ocupados: 1)
Cliente2 llega
Cliente2 entra en un probador  (ocupados: 2)
Cliente3 llega
Cliente4 llega
Cliente3 entra en un probador  (ocupados: 3)
Cliente5 llega
...
Cliente3 sale del probador     (ocupados: 2)
Cliente4 entra en un probador  (ocupados: 3)
...
Máximo a la vez en los probadores: 3
Permisos libres al final: 3
```

Con el semáforo normal, el orden de entrada **no** sigue el de llegada (llegan 1, 4, 6, 2, 7, 8, 3, 5 y entran 1, 4, 6, 2, 8, 3, 7, 5). Con el justo, entran en el mismo orden en que piden el probador.

1. **¿Por qué `release()` en un `finally` y `acquire()` fuera del `try`?** El `finally` garantiza que el probador se **devuelve siempre**, aunque el cliente sea interrumpido mientras se prueba la ropa. Si no, el semáforo perdería un permiso para siempre y la tienda funcionaría con 2 probadores. El `acquire()` va **fuera** porque, si lanza `InterruptedException`, el cliente **no ha cogido** ningún probador: si estuviera dentro del `try`, el `finally` haría un `release()` de un permiso que no tenía y crearía un probador de más.
2. **¿Y con `wait()`/`notifyAll()`?** Habría que programar a mano un contador de probadores libres en una clase con métodos `synchronized`: `coger()` con `while (libres == 0) wait(); libres--;` y `soltar()` con `libres++; notifyAll();`. Eso es justo lo que el `Semaphore` ya trae hecho y probado: menos código, menos errores (`if` en vez de `while`, `notifyAll()` olvidado), y la opción de ser justo con un parámetro.
3. **Un `acquire()` y dos `release()` sobre `Semaphore(3)`:**

   ```text
   Permisos: 4
   ```

   Quedan **4**: el semáforo **no recuerda** quién tiene permisos ni cuántos había al principio, solo cuenta. En la tienda aparecería un **cuarto probador** que no existe y entrarían 4 clientes a la vez. Por eso cada `release()` tiene que corresponder a un `acquire()` que salió bien.

### 7.2 · La impresora

**Código:** [`bloque7/impresora`](../soluciones/bloque5-7/src/bloque7/impresora/). `Impresora` con `Semaphore(1)`; `ImpresoraSinControl` es la primera prueba; `Oficinista` recibe su paciencia (0 = paciente).

```text
--- Sin control ---
    Luis · documento 1 · línea 1
    Marta · documento 1 · línea 1
    Ana · documento 1 · línea 1
    Marta · documento 1 · línea 2
    ...
Tiempo: 414 ms · documentos sin imprimir: 0

--- Con semáforo ---
    Ana · documento 1 · línea 1
    Ana · documento 1 · línea 2
    ...
Tiempo: 1219 ms · documentos sin imprimir: 0

--- Ampliación: Luis y Marta, impacientes (300 ms) ---
    Ana · documento 1 · línea 1
    ...
  Marta se cansa de esperar: deja el documento 1 para luego
  Luis se cansa de esperar: deja el documento 1 para luego
    ...
  Luis se cansa de esperar: deja el documento 2 para luego
Tiempo: 612 ms · documentos sin imprimir: 3
```

Sin control, las líneas se **mezclan** y tarda 0,4 s (todo a la vez). Con el semáforo, cada documento sale entero y tarda 1,2 s (6 documentos × 200 ms, de uno en uno).

1. **¿Cuántos permisos tiene? ¿En qué se parece a `synchronized`?** **Uno**: es un **mutex**. Se parece en que solo un hilo imprime a la vez. Se diferencia en que el semáforo **no tiene dueño** (cualquier hilo podría hacer `release()`, incluso uno que no hizo `acquire()`), **no es reentrante** (si el mismo hilo hace dos `acquire()` se bloquea a sí mismo), permite **esperar con tiempo límite** (`tryAcquire(t, unidad)`) y ser justo, y hay que soltarlo a mano en un `finally`. `synchronized` se suelta solo al salir del bloque.
2. **Ampliación: si `tryAcquire()` devuelve `false`, ¿hay que hacer `release()`?** **No**: `false` significa que **no ha cogido** el permiso. Si hiciera `release()`, añadiría un permiso que no existía y a partir de ahí podrían imprimir **dos** a la vez. Por eso el `return false` va **antes** del `try/finally`.

> Fíjate en que, con el semáforo normal, Ana imprime sus dos documentos seguidos: al soltar el permiso lo vuelve a pedir enseguida y se lo lleva antes de que despierten los demás (*barging*). En la ampliación, eso hace que Luis y Marta se cansen.

### 7.3 · La cinta del sushi con semáforos

**Código:** [`bloque7/sushi`](../soluciones/bloque5-7/src/bloque7/sushi/). `CintaSemaforos` con `huecos`, `llenos` y `mutex`; `CintaCola` con `ArrayBlockingQueue`; `CintaSemaforosMal` y `RestauranteMal` para la pregunta 2.

```text
--- Tres semáforos ---
Platos comidos: 24 de 24 · 3308 ms

--- ArrayBlockingQueue ---
Platos comidos: 24 de 24 · 3134 ms

--- Mutex primero (mal a propósito) ---
¡Se han quedado bloqueados! (interbloqueo)
```

1. **Valores iniciales.** `huecos = 5`: cuenta los **huecos libres** (al principio, toda la cinta); el cocinero hace `acquire()` y el cliente `release()`. `llenos = 0`: cuenta los **platos** que hay (ninguno); el cliente hace `acquire()` y el cocinero `release()`. `mutex = 1`: **protege el array** y los índices para que solo un hilo los toque a la vez; los dos hacen `acquire()` y `release()`.
2. **Coger primero el `mutex`.** Se bloquea (las 4 ejecuciones). Un cliente coge el `mutex` y, como la cinta está vacía, se duerme en `llenos.acquire()` **con el mutex cogido**. Ningún cocinero puede entrar a poner un plato, porque espera el mutex, y el cliente espera un plato: **interbloqueo**. La regla: primero el semáforo que **cuenta** (y puede hacer esperar mucho) y después el que **protege** (que se suelta enseguida).
3. **Comparación.** `wait()`/`notifyAll()` (6.2): hay que escribir el `while`, el `notifyAll()` y el buffer, y es fácil equivocarse. Semáforos: más explícito, pero el orden de los `acquire()` importa y un `release()` de más rompe la cuenta. `ArrayBlockingQueue`: **tres líneas**, sin cerrojos visibles, probada y con opciones (`offer` con tiempo, `poll`…). En un programa real elegiría la **cola**: las otras dos sirven para entender lo que hay debajo.

### 7.4 · La receta

**Código:** [`bloque7/receta`](../soluciones/bloque5-7/src/bloque7/receta/). Un `Semaphore(0)` por paso que avisa. `Tarea` hace `acquire()` de cada semáforo de `espera`, trabaja y hace `release()` de cada uno de `avisa`. `Cocina` las arranca al revés.

```text
[ 0,0 s] INICIO rallar queso
[ 0,0 s] INICIO picar verdura
[ 0,0 s] INICIO hervir agua
[ 0,8 s] FIN    rallar queso
[ 1,1 s] FIN    picar verdura
[ 1,1 s] INICIO sofreír
[ 2,6 s] FIN    sofreír
[ 3,0 s] FIN    hervir agua
[ 3,0 s] INICIO cocer pasta
[ 5,0 s] FIN    cocer pasta
[ 5,0 s] INICIO mezclar
[ 5,6 s] FIN    mezclar
[ 5,6 s] Ana se sirve
[ 5,6 s] Luis se sirve
[ 5,6 s] Marta se sirve
Receta terminada en 5554 ms
```

1. **¿Con qué valor empiezan?** Con **0**: significa «este paso **todavía no ha terminado**». Quien depende de él se queda en `acquire()` hasta que el paso hace `release()` al acabar. Un semáforo a 0 sirve para **avisar** de que algo ha ocurrido.
2. **¿Cuánto tarda?** **5,5 s**: lo que marca el **camino crítico**, la cadena más larga de dependencias: hervir (3) → cocer (2) → mezclar (0,5). La otra rama, picar (1) → sofreír (1,5), acaba a los 2,5 s, y rallar, a los 0,8 s; esas esperan a la pasta. Para acelerar la receta solo sirve acortar el camino crítico.
3. **¿Funciona igual en orden inverso?** **Sí.** «mezclar» arranca primero y se queda en `acquire()` hasta que lleguen los avisos. Y si un paso termina antes de que arranque el que depende de él, el `release()` **queda guardado** como permiso y el `acquire()` posterior pasa sin esperar. Con `join()` sobre un hilo **que no ha arrancado**, `join()` vuelve **enseguida** (el hilo no está vivo) y el paso empezaría antes de tiempo. Con un `notify()` hecho **cuando nadie espera**, el aviso **se pierde** y el que llega después a `wait()` duerme para siempre. El semáforo **recuerda** los avisos; `notify()` no.
4. **Ampliación: ¿cómo se sirven los tres con un solo `release()`?** Con un **relevo**: cada comensal hace `acquire()` del único permiso, se sirve y lo **devuelve** con `release()`, y así lo coge el siguiente. Otra opción sería que «mezclar» hiciera `release(3)`, pero entonces tendría que saber cuántos comensales hay.

### 7.5 · La montaña rusa

**Código:** [`bloque7/atraccion/Atraccion.java`](../soluciones/bloque5-7/src/bloque7/atraccion/Atraccion.java).

```text
  Carlos sube (1/4)
  Elena sube (2/4)
  Ana sube (3/4)
  Bea sube (4/4)
Sale el vagón con [Carlos, Elena, Ana, Bea]
  Vuelta 1 en marcha...
  Carlos baja
  ...
  Bea baja
  Jorge sube (1/4)
  ...
Sale el vagón con [Gema, Lara, David, Fran]
  Vuelta 3 en marcha...
  ...
Atracción cerrada. Errores (subir con el vagón en marcha): 0
```

1. **Semáforos usados.**

   | Semáforo | Empieza | `acquire()` | `release()` | Para qué |
   | --- | --- | --- | --- | --- |
   | `puedeSubir` | 0 | cada pasajero, en `subir()` | el vagón, `release(4)` en `cargar()` | Asientos libres: solo los hay mientras carga |
   | `lleno` | 0 | el vagón, en `cargar()` | el 4.º pasajero en subir | Avisa de que el vagón está lleno |
   | `puedeBajar` | 0 | cada pasajero, en `bajar()` | el vagón, `release(4)` en `descargar()` | Permiso para bajar al terminar la vuelta |
   | `vacio` | 0 | el vagón, en `descargar()` | el 4.º pasajero en bajar | Avisa de que han bajado todos |
   | `mutex` | 1 | todos | todos | Protege `subidos`, `bajados`, `ocupantes`, `enMarcha` y `errores` |

2. **¿Cómo sabe el vagón que está lleno o vacío?** No lo comprueba él: lo **avisa el último pasajero**. Cada pasajero suma uno a `subidos` (o `bajados`) con el `mutex` cogido, y el que llega a 4 hace `release()` de `lleno` (o `vacio`). El vagón está dormido en `acquire()` hasta ese aviso.
3. **¿Y con 13 pasajeros? ¿Y sin proteger el contador?** Con 13, `Feria` hace 13 / 4 = **3 vueltas**: el pasajero 13 se queda en `puedeSubir.acquire()` **para siempre**, porque el vagón no vuelve a cargar, y el programa **no termina** (el `join()` del main lo espera). Y si dos pasajeros cuentan a la vez **sin `mutex`**, `subidos++` no es atómico (leer, sumar, escribir): los dos pueden leer 3 y escribir 4, o ver 4 los dos y hacer **dos** `release(lleno)`. En el primer caso nadie avisa y el vagón espera para siempre; en el segundo, sobra un permiso y en la vuelta siguiente el vagón **saldría sin estar lleno**.

---

## Bloque 7 · Grupos de hilos y sincronizadores

### 7.6 · La corrección de exámenes

**Código:** [`bloque7/examenes`](../soluciones/bloque5-7/src/bloque7/examenes/). `Correccion implements Callable<Integer>`; `Corrector` usa `newFixedThreadPool`, un `Future` por examen y `Collections.synchronizedSet` para los nombres de los hilos. La ampliación es `corregirConInvokeAll`.

```text
  Ilegible: el examen 13 está ilegible
1 profesor(es), submit()    : 39 corregidos, 23 aprobados, 1 ilegibles, media 5,23, 1 hilos, 7661 ms
  Ilegible: el examen 13 está ilegible
4 profesor(es), submit()    : 39 corregidos, 23 aprobados, 1 ilegibles, media 5,23, 4 hilos, 1936 ms
  Ilegible: el examen 13 está ilegible
8 profesor(es), submit()    : 39 corregidos, 23 aprobados, 1 ilegibles, media 5,23, 8 hilos, 1076 ms
  Ilegible: el examen 13 está ilegible
40 profesor(es), submit()   : 39 corregidos, 23 aprobados, 1 ilegibles, media 5,23, 40 hilos, 301 ms
  Ilegible: el examen 13 está ilegible
8 profesor(es), invokeAll() : 39 corregidos, 23 aprobados, 1 ilegibles, media 5,23, 8 hilos, 1180 ms
```

La nota media se puede comprobar: las 39 notas `(examen * 7) % 11` suman 204, y 204 / 39 = 5,23.

1. **¿Por qué `Callable` y no `Runnable`?** Porque la corrección **devuelve un resultado** (la nota) y **puede lanzar una excepción comprobada**. `Runnable.run()` es `void` y no puede lanzar `InterruptedException`; `Callable<Integer>.call()` devuelve un `Integer` y declara `throws Exception`.
2. **Hilos y tiempos.** Cada grupo crea **exactamente** los hilos que se le piden (1, 4, 8 y 40; se ve en la columna «hilos») y los **reutiliza** para todas las tareas. Tarda unos 40 × 200 ms / N: **7,6 s**, **2 s**, **1,1 s** y **0,3 s**. Con 40 hilos tarda tan poco porque corregir es una **espera** (`sleep`): los hilos dormidos no usan CPU, así que pueden esperar los 40 a la vez. Si corregir fuera un **cálculo**, con 12 núcleos no se ganaría nada con más de 12 hilos: los demás tendrían que turnarse en la CPU, y crear y cambiar de hilo añade coste.
3. **¿Cómo llega al main la excepción del 13?** La lanza `call()` en un hilo del grupo; el grupo **la captura** y la guarda en el `Future` de ese examen. Cuando el main hace `f.get()`, recibe una **`ExecutionException`** que la envuelve, y `getCause()` devuelve la `IllegalStateException` original. Las demás tareas no se enteran y se corrigen igual.
4. **¿Y si se olvida `shutdown()`?** El programa **no termina**: los hilos del grupo no son *daemon* y se quedan esperando tareas nuevas para siempre. Comprobado con un programa de prueba que hace un `submit()` sin `shutdown()`: imprime el resultado y sigue vivo hasta que se mata.

   **Ampliación:** `invokeAll()` manda **todas** las tareas de golpe y **espera a que terminen todas** antes de devolver los `Future`, que ya están hechos; el `get()` no espera. Con `submit()` se puede empezar a recoger notas mientras se corrigen las demás.

### 7.7 · La carrera

**Código:** [`bloque7/carrera`](../soluciones/bloque5-7/src/bloque7/carrera/). `Clasificacion` con `ConcurrentLinkedQueue` + `AtomicInteger`; `Carrera` con dos `CountDownLatch` y `await(4, SECONDS)`.

```text
Juez: ¡YA!
  Ana llega a la meta
  Carla llega a la meta
  Eva llega a la meta
  Bruno llega a la meta
  Dani llega a la meta
Juez: meta cerrada. Faltan 1 corredor(es)
Clasificación:
  1.º Ana    1,63 s
  2.º Carla  1,66 s
  3.º Eva    1,99 s
  4.º Bruno  2,21 s
  5.º Dani   2,29 s
  Fran llega a la meta
```

1. **Valores iniciales.** `salida = 1`: el **juez** hace `countDown()` (la señal) y **los 6 corredores** hacen `await()`. `llegada = 6`: **cada corredor** hace `countDown()` al llegar y **el juez** hace `await()`.
2. **¿Cómo se cierra la meta a los 4 s?** Con `llegada.await(4, TimeUnit.SECONDS)`, que devuelve `false` si se acaba el tiempo con la cuenta sin llegar a 0; `getCount()` dice cuántos faltan. Fran tarda 6 s: el juez publica sin él, y él llega después («Fran llega a la meta» sale tras la clasificación). El programa **termina igualmente** porque Fran **no está bloqueado**: está corriendo (un `sleep(6000)`) y, al acabar, se apunta, hace `countDown()` aunque ya nadie espere, y su hilo termina. Si estuviera esperando algo que nunca llega, el programa no acabaría.
3. **¿Vale el mismo `CountDownLatch` para una segunda carrera?** **No**: un `CountDownLatch` **no se puede reiniciar**. Cuando llega a 0, se queda abierto para siempre y todos los `await()` posteriores pasan sin esperar: en la segunda carrera saldrían todos sin señal. Habría que crear uno nuevo, o usar una `CyclicBarrier`, que sí se reinicia.
4. **¿Y con un `ArrayList` y un `int` normales?** `puesto++` no es atómico: dos corredores que llegan a la vez pueden leer el mismo valor y recibir **el mismo puesto**, o saltarse uno. Y `ArrayList.add()` a la vez desde dos hilos puede **perder** un corredor, dejar un hueco `null` o lanzar `ArrayIndexOutOfBoundsException` al crecer el array interno. Aquí, con 6 corredores separados por milisegundos, sería raro verlo, pero el código sería incorrecto.

> **FYI:** el puesto y la inserción en la cola son dos operaciones atómicas distintas. Si dos corredores llegaran en el mismo instante, la cola podría tener «3.º» antes que «2.º». Los puestos seguirían siendo únicos, pero se reparten **al apuntarse**, no por el tiempo medido: si el planificador retrasa a un corredor más rápido, podría recibir un puesto peor.

### 7.8 · La excursión

**Código:** [`bloque7/excursion`](../soluciones/bloque5-7/src/bloque7/excursion/). `Recuento` cuenta la etapa; `Senderista` hace `refugio.await(3, SECONDS)` y trata `TimeoutException` y `BrokenBarrierException`.

```text
--- Todos llegan ---
Óscar llega al refugio de la etapa 1
Leo llega al refugio de la etapa 1
Ana llega al refugio de la etapa 1
Marta llega al refugio de la etapa 1
== Todos en el refugio: etapa 1 terminada ==
...
== Todos en el refugio: etapa 3 terminada ==
Fin de la excursión: 4118 ms

--- Leo se retira en la etapa 2 ---
== Todos en el refugio: etapa 1 terminada ==
Ana llega al refugio de la etapa 2
Leo se retira en la etapa 2
Marta llega al refugio de la etapa 2
Óscar llega al refugio de la etapa 2
Marta ve la barrera rota: se suspende la excursión
Ana se cansa de esperar: se suspende la excursión
Óscar ve la barrera rota: se suspende la excursión
Fin de la excursión: 5384 ms
```

1. **¿Por qué basta una barrera? ¿Valdría un `CountDownLatch`?** Porque la `CyclicBarrier` es **cíclica**: cuando llegan los 4, ejecuta la acción, los suelta y **se reinicia sola** para la etapa siguiente. Un `CountDownLatch` no: se queda a 0 y no frena a nadie más, así que haría falta **uno por etapa**.
2. **¿Quién ejecuta la acción? ¿Necesita `synchronized`?** La ejecuta **el último hilo en llegar** a la barrera, antes de soltar a los demás. No necesita `synchronized`: en cada etapa la ejecuta **un solo hilo** mientras los otros están parados en `await()`, y la barrera garantiza que lo que escribe esa acción lo ven los hilos que suelta y el que la ejecute la próxima vez.
3. **Comparación con la montaña rusa.** En el 7.5 tuve que programar a mano lo que la barrera trae hecho: un contador protegido con `mutex`, el «último avisa» con un semáforo a 0 y el reinicio del contador en cada vuelta. La `CyclicBarrier` hace todo eso en una línea, y además la acción de barrera, el tiempo límite y la gestión de la barrera rota. La montaña rusa es más compleja porque tiene **dos tipos de hilos** (vagón y pasajeros) y dos fases (subir y bajar).
4. **Ampliación.** Si los demás hicieran `await()` **sin tiempo**, esperarían a Leo **para siempre** y el programa no terminaría. Con tiempo límite aparecen **dos** excepciones: `TimeoutException` en el hilo al que **se le acaba** el tiempo, que **rompe** la barrera, y **`BrokenBarrierException`** en todos los demás que estaban esperando, que se enteran de que la barrera ya no sirve. Así se suspende la excursión para todos a los 3 s.
