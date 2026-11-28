# Java Algorithms

Repositorio de estudio y práctica de algoritmos, estructuras de datos y preguntas de entrevistas técnicas en Java. Incluye soluciones con diferentes enfoques, ejemplos ejecutables, ejercicios sobre el lenguaje y demostraciones de concurrencia.

## Contenido

| Carpeta | Qué contiene |
| --- | --- |
| [Book](src/main/java/Book/) | Implementaciones de los 120 capítulos de *JAVA Coding Interview Questions With Solution*, de Program Creek. |
| [Concurrency](src/main/java/Concurrency/) | Ejemplos de sincronización con `CountDownLatch`, `ReentrantLock` y `ReentrantReadWriteLock`. |
| [Questions](src/main/java/Questions/) | Preguntas y ejemplos sobre herencia, excepciones, inicialización estática, cadenas, interfaces funcionales, streams y otros conceptos de Java. |
| [Others](src/main/java/Others/) | Ejercicios adicionales de arrays, rotaciones y recorridos de matrices. |
| [Tests](src/main/java/Tests/) | Retos de programación, como The Power Sum, Balanced Braces y Team Formation. |
| [src/test/java/Book](src/test/java/Book/) | Pruebas automatizadas con JUnit 5 para los algoritmos del libro. |
| [docs](docs/JAVA_Coding_Interview_Questions_Markdown/) | Libro de referencia en PDF, versión Markdown e ilustraciones. |

Los ejercicios de `Book` cubren arrays, cadenas, búsqueda, ordenación, ventanas deslizantes, pilas, colas, listas enlazadas, matrices, grafos, backtracking y programación dinámica. Algunos ejemplos son Two Sum, Word Ladder, LRU Cache, Merge Intervals y Number of Islands.

## Organización de los ejercicios

Cada problema de `Book` tiene su propio paquete:

```text
src/main/java/Book/RotateArray/
├── Main.java
├── Strategy.java
├── IntermediateArray.java
├── BubbleRotate.java
└── Reversal.java
```

`Main.java` identifica el capítulo de origen, describe el problema y ejecuta un ejemplo. Las clases de solución contienen los algoritmos; cuando varias alternativas comparten el mismo contrato, implementan una interfaz `Strategy`. Las estructuras auxiliares pertenecen al paquete del ejercicio.

Las pruebas reproducen esta organización en `src/test/java/Book/` y comprueban ejemplos, casos límite, efectos sobre las entradas y resultados frente a referencias independientes.

El [inventario de cobertura](src/main/java/Book/PROGRESS.md) detalla los 120 capítulos, sus variantes y las correcciones realizadas respecto al libro. También recoge los límites de las alternativas didácticas que resultan costosas para entradas grandes.

## Requisitos

- JDK 17, versión indicada en [`.tool-versions`](.tool-versions).
- Gradle Wrapper incluido en el repositorio, con Gradle 8.4.

Usa el mismo JDK en `JAVA_HOME`, en la terminal y en el IDE. El wrapper descarga Gradle y las dependencias necesarias en la primera ejecución.

## Compilar y ejecutar

Desde la raíz del proyecto:

```bash
./gradlew compileJava
java -cp build/classes/java/main Book.TwoSumIII.Main
```

El ejemplo de Two Sum III muestra el resultado de buscar parejas después de añadir números a su estructura:

```text
true
false
true
```

Para ejecutar otro ejercicio, sustituye el nombre completo de la clase. Por ejemplo:

```bash
java -cp build/classes/java/main Book.RotateArray.Main
java -cp build/classes/java/main Concurrency.ReentrantReadWriteLock.LockExample
```

También puedes importar el proyecto como proyecto Gradle en tu IDE y ejecutar el método `main` de cada ejemplo. En Windows utiliza `gradlew.bat` en lugar de `./gradlew`.

## Ejecutar las pruebas

```bash
./gradlew test
```

Para ejecutar únicamente las de un ejercicio:

```bash
./gradlew test --tests '*.TwoSumIII.SolutionTest'
```

El informe HTML se genera en `build/reports/tests/test/index.html`. Para compilar desde cero y ejecutar todas las pruebas, utiliza `./gradlew clean test`.

## Documentación y convenciones

- [Libro en Markdown](docs/JAVA_Coding_Interview_Questions_Markdown/JAVA_Coding_Interview_Questions.md).
- [Libro original en PDF](<docs/JAVA_Coding_Interview_Questions_Markdown/JAVA Coding Interview Questions With Solution.pdf>).
- [Cobertura, variantes y adaptaciones](src/main/java/Book/PROGRESS.md).
- [Skill del proyecto](.agents/skills/book-algorithms/SKILL.md), con las convenciones para añadir, revisar y verificar ejercicios de `Book`.

Al añadir o modificar un ejercicio, conserva la estructura de su paquete, identifica el capítulo de referencia y acompaña los cambios con las verificaciones pertinentes.
