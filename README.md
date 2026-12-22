<p align="center">
  <img src="docs/assets/header.svg" alt="Services and Processes: PSP, 2nd year of DAM, Java" width="100%">
</p>

<p align="center"><b>Coursework for Services and Processes Programming (PSP): processes, threads and concurrency in Java.</b></p>

2nd year of DAM (Multiplatform Application Development), IES Isidra de Guzmán, 2026-27. The module covers multithreading, concurrent processes, network sockets and secure communication; the repo holds the units taught so far.

---

## Getting started

Each project is a plain IntelliJ project (`.iml`, no Maven) with its sources in `src/`. Open the project folder in IntelliJ IDEA, or compile and run it from a terminal with JDK 17 or later:

```bash
git clone https://github.com/joseantoniopastorrivera-dev/services-and-processes-programming.git
cd services-and-processes-programming/ut1-procesos/practica/practicaut1-psp
javac -d out src/PSP/*.java
java -cp out PSP.SumManager 3 < ordenes.txt
```

`SumManager` starts three `SumWorker` child processes and sends them the orders in `ordenes.txt`. Parent processes launch other Java classes, so compile the child class (here `SumWorker`) along with the parent.

To compile every project at once and run the UT2 exam check, as CI does:

```bash
bash .github/scripts/compile_java.sh
```

---

## Units

| Folder | Unit | Key idea |
| --- | --- | --- |
| `ut0-repaso/` | UT0 Review | Java and streams refresher: exercise list (PDF), streams slides and six solved programs in `ejercicios-resueltos/` |
| `ut1-procesos/` | UT1 Processes | A parent creates, connects and waits for child processes with `ProcessBuilder`, `Process` and `ProcessHandle` |
| `ut2-hilos/` | UT2 Threads | Threads share memory: `synchronized`, `Lock` and atomics protect shared data from race conditions, and badly nested locks cause deadlock |

<details>
<summary><b>UT1 Processes in detail</b></summary>

| Path | Contents |
| --- | --- |
| `apuntes/` | Theory PDF, full notes (`apuntes-ut1-procesos.md`) and a quick exam review with the real test questions (`resumen-rapido-ut1.md` and `.pdf`) |
| `apuntes/ejemplos-en-clase/` | Class examples: the `Lanzador*.java` launchers and the IntelliJ project `ut1-ejemplos-comunicacion-procesos` (output, errors, input, redirection, `inheritIO`, pipelines) |
| `ejercicios/` | Exercise statements, the IntelliJ project `ut1-procesos`, and the 12 `ProcessBuilder` and 15 communication exercises explained line by line (`soluciones-*.md`) |
| `practica/` | Process manager practical: statement PDF, the `SumManager` and `SumWorker` project with its order and log files, and an alternative solution |
| `soluciones/` | Code for every exercise and for tasks 1, 2 and 4, valid on Linux and Windows (see `LEEME.md`) |
| `examen/` | The real UT1 exam (09/11/2026) transcribed with solutions (`examen-ut1.md`), the student project as handed out (`ut1-examen-alumno/`) and its solution (`solucion/`) |

</details>

<details>
<summary><b>UT2 Threads in detail</b></summary>

| Path | Contents |
| --- | --- |
| `apuntes/` | Theory PDF and `resumen-rapido-ut2.md`: summary, exam templates, a 20-question mock test and a bank of 45 questions |
| `ejercicios/` | Exercise lists for blocks 1-4 (`ejercicios-ut2.docx`) and 5-7 (`ejercicios-ut2-bloques5-7.docx` and `.pdf`), the unsolved IntelliJ projects `bloque1-4` and `bloque5-7`, and the answers with real outputs (`soluciones-ejercicios-ut2.md` and `soluciones-ejercicios-ut2-bloques5-7.md`) |
| `soluciones/bloque1-4/` | The 14 solved exercises, explained line by line and identical on Linux and Windows; exercise 1.2 (counting primes) also has a solution B with `extends Thread` (`ConHilosB.java` and `ContarPrimosHilo.java`) |
| `soluciones/bloque5-7/` | The 15 solved exercises of blocks 5-7 (deadlock, `wait()`/`notifyAll()`, semaphores, thread pools, `CountDownLatch` and `CyclicBarrier`) with their extensions, plus the deliberately broken copies the questions ask for, run on Linux and Windows |
| `simulacro-examen/` | Practical mock exam in the UT1 format: brief with solutions (`enunciado-simulacro-ut2.md`), student project with `// TODO` markers (`ut2-simulacro-alumno/`) and its solution (`solucion/`) |
| `examen/` | The real UT2 exam (23/11/2026): booklet PDF, test transcribed with reasoned answers (`examen-ut2.md`), the student project as handed out (`ut2-examen-alumno/`) and its solution (`solucion/`) |
| `entrega/` | UT2 submission: an IntelliJ version, a VS Code version with a menu to pick the exercise, and the answers PDF |

</details>

---

## Continuous integration

| Workflow | What it checks |
| --- | --- |
| `Java` (`.github/workflows/java.yml`) | Compiles every `src/` folder with JDK 17 and checks that the UT2 exam's parallel C1 analysis prints the same secret code as the sequential one |
| `Markdown lint` (`.github/workflows/markdown-lint.yml`) | Lints every Markdown file with the rules in `.markdownlint.jsonc` |

---

## Stack

| Area | Tools |
| --- | --- |
| Language | Java 17 |
| Topics | Processes, threads, synchronisation, concurrency |
| IDEs | IntelliJ IDEA, VS Code |
| CI | GitHub Actions, markdownlint |

---

## Maintainer

| | Name | GitHub | Role |
| --- | --- | --- | --- |
| <img src="https://github.com/joseantoniopastorrivera-dev.png?size=120" width="60" height="60" alt="José Antonio Pastor Rivera"> | **José Antonio Pastor Rivera** | [@joseantoniopastorrivera-dev](https://github.com/joseantoniopastorrivera-dev) | Creator |

&copy; 2026-2027 José Antonio Pastor Rivera, IES Isidra de Guzmán (DAM).
