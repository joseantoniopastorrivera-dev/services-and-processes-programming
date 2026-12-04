# Examen UT2 (RA2) · PSP · 23/11/2026 · Operación Vengadores

> **Test del grupo A**, transcrito del cuadernillo [`ut2-examen-ra2-cuadernillo-a.pdf`](ut2-examen-ra2-cuadernillo-a.pdf), con **soluciones razonadas** al final. La profesora no ha publicado plantilla oficial: si la publica, compárala con esta.
> La parte práctica (C1, C2 y C3) está en el cuadernillo. Proyecto de partida sin tocar: [`ut2-examen-alumno/`](ut2-examen-alumno/) · Solución: [`solucion/`](solucion/).
> El `LEEME.txt` del proyecto de partida es de la profesora y cita la carpeta con su nombre original, `UT2_Examen_Alumno`; en el repositorio se llama `ut2-examen-alumno`.

## Índice

- [Normas y puntuación](#normas-y-puntuación)
- [Test · grupo A (2 puntos)](#test--grupo-a-2-puntos)
- [Soluciones del test](#soluciones-del-test)

---

## Normas y puntuación

| Parte | Puntos |
| --- | --- |
| Test · grupo A | 2 |
| C1 · El mensaje de Hydra | 2,5 |
| C2 · Operación Guantelete | 2,5 |
| C3 · El quinjet | 3 |
| **Total** | **10** |

**Test:** 20 preguntas con una sola respuesta correcta. Acierto **+1**, fallo **−1/3**, en blanco **0**. La nota se escala a 2 puntos. Para aprobar, test + práctica **≥ 5**.

---

## Test · grupo A (2 puntos)

**1.** ¿A qué equivale declarar un método `public synchronized void vender()`?
a) A poner todo su código dentro de `synchronized (this) { ... }`
b) A declarar `volatile` todos los atributos de la clase
c) A poner su código dentro de `synchronized (new Object()) { ... }`
d) A poner su código dentro de `synchronized (Thread.currentThread()) { ... }`

**2.** El main ejecuta `hilo.join()` (sin tiempo). Mientras espera, ¿en qué estado está el main?
a) TIMED_WAITING · b) TERMINATED · c) BLOCKED · d) WAITING

**3.** Según las condiciones de Bernstein, ¿qué pareja de instrucciones se puede ejecutar en paralelo?
a) `x = a + 1;` y `a = 5;`
b) `x = a + 1;` y `x = b * 2;`
c) `x = a + 1;` y `y = a * 2;`
d) `x = a + 1;` y `y = x * 2;`

**4.** Un hilo intenta entrar en un bloque `synchronized` cuya llave tiene otro hilo. ¿En qué estado queda?
a) NEW · b) RUNNABLE · c) BLOCKED · d) WAITING

**5.** Un hilo está dentro de `Thread.sleep(5000)` y otro hilo llama a su `interrupt()`. ¿Qué ocurre?
a) El hilo muere inmediatamente, esté donde esté su código
b) Nada hasta que termina el `sleep()`; después, el hilo se detiene solo
c) El hilo vuelve a empezar el `sleep(5000)` desde el principio
d) `sleep()` lanza `InterruptedException`

**6.** Los hilos de un mismo proceso...
a) tienen cada uno su propio PID asignado por el sistema operativo
b) no pueden ejecutarse en núcleos distintos del procesador
c) se comunican obligatoriamente mediante ficheros o tuberías
d) comparten la memoria (los objetos)

**7.** Un cálculo tarda 8 s con un hilo. Lo repartes en 4 hilos en un ordenador con 4 núcleos. ¿Qué es lo más probable?
a) Tarda unos 32 s, porque cada hilo repite el trabajo completo
b) Tarda lo mismo, porque en Java los hilos no se ejecutan a la vez
c) Tarda exactamente 2 s, porque el trabajo se divide entre cuatro
d) Algo más de 2 s

**8.** La clase `Taxi` ya hereda de `Vehiculo` y queremos ejecutar cada taxi en un hilo. ¿Qué hacemos?
a) Que `Taxi` implemente `Runnable` y pasarlo a `new Thread(taxi)`
b) Declarar `synchronized` el método `run()` de `Taxi` para que Java cree el hilo
c) Hacer que `Taxi` herede también de `Thread`, separando las clases con una coma
d) Llamar a `Thread.currentThread().run()` dentro del constructor de `Taxi`

**9.** Un hilo ejecuta este código y otro hilo lo interrumpe con `interrupt()`. ¿Qué ocurre?

```java
while (true) {
    try { System.out.println("Vigilando"); Thread.sleep(500); }
    catch (InterruptedException e) { System.out.println("Me han avisado"); }
}
```

a) Muestra «Me han avisado» y sigue vigilando
b) El programa termina con un error porque la excepción no se vuelve a lanzar
c) Muestra «Me han avisado» y el hilo termina
d) No muestra nada, porque `interrupt()` no afecta a un hilo que está dormido

**10.** ¿Qué ocurre si llamas a `hilo.run()` en lugar de `hilo.start()`?
a) Se crea el hilo, pero se queda en estado NEW hasta que alguien llame a `start()`
b) `run()` se ejecuta en el hilo que lo llama
c) Lo mismo que con `start()`: Java detecta la llamada y crea el hilo igualmente
d) Lanza `IllegalThreadStateException`, porque `run()` solo lo puede llamar la JVM

**11.** ¿Cuántas veces se puede llamar a `start()` sobre el mismo objeto `Thread`?
a) Dos veces: una para iniciarlo y otra para reanudarlo después de un `sleep()`
b) Ninguna si el hilo es daemon, porque los daemon arrancan solos al crearlos
c) Las veces que se quiera, siempre que el hilo anterior ya haya terminado
d) Una sola vez

**12.** Con `AtomicInteger contador`, ¿qué instrucción incrementa el valor de forma atómica?
a) `contador.getAndSet(1);`
b) `contador.incrementAndGet();`
c) `int n = contador.intValue() + 1;`
d) `contador.set(contador.get() + 1);`

**13.** El main lanza un hilo daemon que ejecuta un bucle infinito, y después el main termina. ¿Qué pasa?
a) El main espera automáticamente a que el daemon complete su vuelta del bucle
b) La JVM lanza una excepción porque queda un hilo sin terminar
c) El programa no termina nunca, porque el hilo sigue dentro del bucle
d) El programa termina

**14.** ¿Qué consigue `hilo.setPriority(Thread.MAX_PRIORITY)`?
a) Garantiza que ese hilo termine antes que todos los demás
b) Hace que el hilo se ejecute en exclusiva hasta terminar
c) Lo sugiere al planificador
d) Solo tiene efecto si el hilo se ha marcado antes como daemon

**15.** ¿En cuál de estas situaciones aporta más usar varios hilos?
a) Un programa que pide un número por teclado, calcula su cuadrado y lo muestra
b) Un programa que calcula el factorial de 5 y termina inmediatamente
c) Un script que copia un único fichero pequeño de una carpeta a otra
d) Un editor que autoguarda el documento mientras escribes

**16.** Un hilo está ejecutando `Thread.sleep(1000)`. ¿En qué estado está?
a) RUNNABLE · b) WAITING · c) BLOCKED · d) TIMED_WAITING

**17.** ¿Qué hace `hilo.join(0)`?
a) Espera 0 ms y después interrumpe el hilo
b) Lanza `IllegalArgumentException` porque el tiempo debe ser positivo
c) Vuelve inmediatamente, sin esperar
d) Espera hasta que el hilo termine

**18.** Dos hilos ejecutan cada uno 1000 veces `contador++` sobre el mismo objeto, sin sincronizar. ¿Cuál es el valor final?
a) Puede ser mayor que 2000 si los dos hilos suman a la vez
b) 2000 o menos
c) Siempre 2000, porque `++` es una sola instrucción de Java
d) Siempre 1000, porque cada hilo sobrescribe el trabajo del otro

**19.** Declaramos `private volatile int contador;` y varios hilos hacen `contador++`. ¿Qué ocurre?
a) Ya no se pierde ningún incremento, porque `volatile` hace atómica la operación
b) El compilador da un error, porque `volatile` no se puede usar con `++`
c) `contador++` se ejecuta en un único paso porque se lee directamente de memoria
d) Se ven los cambios, pero se siguen perdiendo incrementos

**20.** La tarea tarda 5 s. ¿Qué muestra este fragmento?

```java
Thread t = new Thread(tarea);
t.start();
t.join(2000);
System.out.println(t.isAlive());
```

a) `true`
b) Lanza `InterruptedException` porque el hilo no ha terminado a tiempo
c) `false`, porque `join(2000)` detiene el hilo cuando pasan los 2 segundos
d) No muestra nada hasta que pasan los 5 s y termina la tarea

---

## Soluciones del test

| 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 | 13 | 14 | 15 | 16 | 17 | 18 | 19 | 20 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| a | d | c | c | d | d | d | a | a | b | d | b | d | c | d | d | d | b | d | a |

| Pregunta | Por qué |
| --- | --- |
| 1 | Un método `synchronized` de instancia usa como llave el propio objeto (`this`). Con `new Object()` cada llamada tendría una llave distinta y no protegería nada |
| 2 | `join()` sin tiempo espera indefinidamente: WAITING. Con tiempo sería TIMED_WAITING |
| 3 | Bernstein: ninguna escribe lo que la otra lee o escribe. En c) las dos solo leen `a` y escriben variables distintas |
| 4 | Esperar la llave de un monitor es BLOCKED; WAITING es para `wait()` o `join()` |
| 5 | `sleep()` se despierta lanzando `InterruptedException`; el hilo decide en el `catch` qué hacer |
| 6 | Comparten el heap del proceso; el PID es del proceso, no de cada hilo |
| 7 | Hay sobrecoste de crear y coordinar hilos, así que algo más de 8 / 4 = 2 s |
| 8 | Java no tiene herencia múltiple de clases: se implementa `Runnable` |
| 9 | El `catch` está dentro del `while (true)`: captura la excepción, muestra el mensaje y vuelve al bucle |
| 10 | `run()` es una llamada normal: no crea hilo y se ejecuta en el hilo actual |
| 11 | Un segundo `start()` lanza `IllegalThreadStateException`, aunque el hilo ya haya terminado |
| 12 | `incrementAndGet()` lee, suma y escribe en una sola operación atómica; d) son dos pasos separados |
| 13 | La JVM termina cuando solo quedan hilos daemon |
| 14 | La prioridad es una pista para el planificador del sistema operativo; no garantiza nada |
| 15 | El autoguardado es trabajo en segundo plano mientras el usuario sigue escribiendo |
| 16 | `sleep()` con tiempo es TIMED_WAITING |
| 17 | `join(0)` significa «sin límite de tiempo», igual que `join()` |
| 18 | `++` es leer, sumar y escribir: se pierden incrementos, nunca se ganan |
| 19 | `volatile` da visibilidad, no atomicidad: `contador++` sigue siendo tres pasos |
| 20 | Tras 2 s el `join` vuelve sin detener el hilo, que sigue vivo: muestra `true` |
