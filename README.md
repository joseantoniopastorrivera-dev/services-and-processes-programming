<p align="center">
  <img src="docs/assets/header.svg" alt="Services and Processes: PSP, 2nd year of DAM, Java" width="100%">
</p>

<p align="center"><b>Coursework for Services and Processes Programming (PSP): processes, threads and concurrency in Java.</b></p>

2nd year of DAM (Multiplatform Application Development), IES Isidra de Guzmán, 2026-27. The module covers multithreading, concurrent processes, network sockets and secure communication.

---

## Units

| Folder | Unit | Contents |
| --- | --- | --- |
| `ut0-repaso/` | UT0 Review | Introductory exercises and core concepts; Java solutions in `ejercicios-resueltos/` |
| `ut1-procesos/` | UT1 Processes | Creating, managing and connecting processes with `ProcessBuilder`, `Process` and `ProcessHandle` |
| `ut2-hilos/` | UT2 Threads | Multithreading and synchronisation: race conditions, `volatile`, `synchronized`, `Lock`, atomics and deadlock |

<details>
<summary><b>UT1 Processes in detail</b></summary>

| Path | Contents |
| --- | --- |
| `apuntes/apuntes-ut1-procesos.md` | Full UT1 notes: `ProcessBuilder`, `Process`, `ProcessHandle`, redirection, communication and Linux/Windows differences |
| `ejercicios/soluciones-*.md` | The 12 `ProcessBuilder` exercises and the 15 communication exercises, explained line by line with reflections |
| `apuntes/resumen-rapido-ut1.md` (and `.pdf`) | Quick exam review with the questions from the real test |
| `soluciones/` | Code for every solution and for tasks 1, 2 and 4, valid on Linux and Windows (see `LEEME.md`) |
| `examen/` | The real UT1 exam (09/11/2026) transcribed with solutions (`examen-ut1.md`), the student project as handed out (`ut1-examen-alumno/`) and its solution (`solucion/`) |

</details>

<details>
<summary><b>UT2 Threads in detail</b></summary>

| Path | Contents |
| --- | --- |
| `apuntes/` | Theory, documentation and examples on multithreading and synchronisation; `resumen-rapido-ut2.md` adds exam templates, a 20-question mock test and a bank of 45 questions |
| `examen/` | The real UT2 exam (23/11/2026): booklet PDF, test transcribed with reasoned answers (`examen-ut2.md`), the student project as handed out (`ut2-examen-alumno/`) and its solution (`solucion/`) |
| `simulacro-examen/` | Practical mock exam in the UT1 format: brief with solutions (`enunciado-simulacro-ut2.md`), student project with `// TODO` markers (`ut2-simulacro-alumno/`) and its solution (`solucion/`) |
| `entrega/` | UT2 submission: an IntelliJ version, a VS Code version with a menu to pick the exercise, and the answers PDF |
| `ejercicios/` | Exercise list (`ejercicios-ut2.docx`), the unsolved IntelliJ project `bloque1-4` and `soluciones-ejercicios-ut2.md` |
| `soluciones/bloque1-4/` | The 14 solved exercises, explained line by line and identical on Linux and Windows; exercise 1.2 (counting primes) also has a solution B with `extends Thread` (`ConHilosB.java` and `ContarPrimosHilo.java`) |

</details>

---

## Stack

| Area | Tools |
| --- | --- |
| Language | Java |
| Topics | Threads, multiprocessing, synchronisation, concurrency |
| IDEs | IntelliJ IDEA, VS Code |

---

## Maintainer

| | Name | GitHub | Role |
| --- | --- | --- | --- |
| <img src="https://github.com/joseantoniopastorrivera-dev.png?size=120" width="60" height="60" alt="José Antonio Pastor Rivera"> | **José Antonio Pastor Rivera** | [@joseantoniopastorrivera-dev](https://github.com/joseantoniopastorrivera-dev) | Student |

&copy; 2026-2027 José Antonio Pastor Rivera, IES Isidra de Guzmán (DAM).
