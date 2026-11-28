---
name: book-algorithms
description: Trasladar o completar algoritmos del libro JAVA Coding Interview Questions en src/main/java/Book, respetando sus paquetes, ejemplos ejecutables y clases de solución. Usar también para revisar qué ejercicios y variantes del libro faltan en esa carpeta.
---

# Algoritmos del libro

## Fuente y alcance

Trabaja desde la raíz del repositorio `java-algorithms`. Las rutas siguientes son relativas a ella:

- Fuente principal: `docs/JAVA_Coding_Interview_Questions_Markdown/JAVA_Coding_Interview_Questions.md`.
- Destino: `src/main/java/Book/`.
- PDF de consulta si la conversión resulta ambigua: `docs/JAVA_Coding_Interview_Questions_Markdown/JAVA Coding Interview Questions With Solution.pdf`.
- Ilustraciones del Markdown: `docs/JAVA_Coding_Interview_Questions_Markdown/java_interview_images/`; sus enlaces son relativos al Markdown.
- Inventario de cobertura y adaptaciones: `src/main/java/Book/PROGRESS.md`.
- Configuración: `build.gradle`, `.tool-versions` y `gradle/wrapper/gradle-wrapper.properties`.

El Markdown contiene 120 capítulos numerados y varias soluciones en algunos capítulos. Lee el cuerpo de cada capítulo, no solo el índice o los bloques de código. No cambies la fuente al implementar ejercicios. No traslades implementaciones a `Questions`, `Others` o `Tests`: que exista una solución allí no significa que esté trasladada a `Book`.

Respeta el alcance de la petición actual: preparar un inventario o este skill no implica empezar a implementar. Si se pide completar todo el libro, incluye los ejercicios parcialmente trasladados y las variantes pendientes.

## Revisar antes de crear

1. Enumera los capítulos reales con `rg -n '^## [0-9]+ '` sobre la fuente y contrástalos con los archivos actuales de `Book`.
2. Lee los archivos del ejercicio si ya existe y uno de los ejemplos de estructura que se indican abajo. Conserva nombres y API de las implementaciones existentes.
3. Para trabajos extensos, registra por número de capítulo las variantes presentes, pendientes y verificadas. Actualiza ese seguimiento durante el trabajo; una carpeta existente o una explicación en comentarios no acredita una implementación.

Referencias locales de estructura:

| Caso | Archivos que consultar en `src/main/java/Book/` |
| --- | --- |
| Varias estrategias | `RotateArray/{Main,Strategy,IntermediateArray,BubbleRotate,Reversal}.java` |
| Variantes con nombres del libro | `EvaluateReversePolishNotation/{Main,Strategy,NaiveApproach,AcceptedSolution}.java` |
| Una solución | `IsomorphicStrings/{Main,JavaSolution}.java` |
| Solución y clase auxiliar | `WordLadder/{Main,Solution,WordNode}.java` y `WordLadderII/{Main,Solution,WordNode}.java` |
| API estática conservada | `MedianOfTwoSortedArrays/Main.java` mantiene los métodos originales; `KthElement.java` y `MedianComparison.java` implementan ambas propuestas mediante `Strategy.java` |

El inventario registra implementaciones de los 120 capítulos y pruebas por paquete en `src/test/java/Book/`. Vuelve a inspeccionar el repositorio en cada sesión y actualiza el inventario si cambia la cobertura.

## Estructura de cada ejercicio

### Carpeta y paquete

- Crea `src/main/java/Book/<ProblemName>/` con nombre inglés en PascalCase, sin espacios, números de capítulo ni subcarpetas por categoría.
- Declara `package Book.<ProblemName>;` en todos sus archivos. Conserva la `B` mayúscula de `Book`.
- Usa un nombre Java válido: por ejemplo, `ThreeSum` para `3Sum`. Mantén sufijos como `II` o `III` cuando distingan problemas diferentes.
- Hay títulos repetidos o truncados en la conversión: capítulos 34/35, 41/42 y 105/106, entre otros. Distingue los problemas leyendo sus restricciones y usa nombres diferenciados, como un sufijo `II` cuando corresponda. No sobrescribas un capítulo con otro por compartir título.

### `Main.java`

- Encabeza los comentarios con `// Chapter N: Title`, usando el número y el título del capítulo de la fuente para identificar su procedencia.
- Incluye el enunciado y un ejemplo de entrada/salida en comentarios `//` en inglés antes de `public class Main`, siguiendo los ejemplos existentes.
- Añade `public static void main(String[] args)` con datos literales y salida por consola. Debe poder ejecutarse por sí mismo, sin entrada interactiva ni dependencias de otros ejercicios.
- Declara las soluciones como campos estáticos `sol` o `sol1`, `sol2`, etc. Para varias alternativas que comparten interfaz, usa el tipo `Strategy`.
- Mantén la lógica del algoritmo en las clases de solución de los nuevos ejercicios. La mediana es una excepción existente, no una plantilla que obligue a concentrar nuevas soluciones en `Main`.
- Muestra resultados legibles: contenido de arrays, matrices y listas; para nodos, sus valores. Si una operación devuelve una longitud lógica, muestra también el tramo válido cuando ayude a entenderla.
- Para estructuras con estado, como cachés, pilas o colas, demuestra una secuencia de operaciones y sus resultados.

### Soluciones e interfaz

- Con una sola alternativa, usa `Solution.java` o `JavaSolution.java`, atendiendo al nombre de la sección del libro y al estilo del ejercicio existente. No añadas una interfaz sin necesidad.
- Con varias alternativas del mismo problema y contrato, crea `Strategy.java` con la firma común y una clase por alternativa que haga `implements Strategy` y use `@Override`.
- Da a las clases nombres que describan el enfoque o la sección: `Sorting`, `QuickSelect`, `Heap`, `NaiveApproach`, `AcceptedSolution`, etc. Evita colisiones entre los múltiples `public class Solution` del Markdown.
- Preserva el nombre, tipos de parámetros, retorno y comportamiento del método del libro cuando sean utilizables en Java. Una interfaz no debe alterar el contrato del problema para encajar alternativas distintas.
- Conserva las operaciones públicas y constructores de estructuras con estado, por ejemplo `LRUCache`, `NumMatrix` o `MovingAverage`. No fuerces un constructor dentro de `Strategy` ni conviertas esas estructuras en un único método sin estado.
- Extrae tipos auxiliares propios del ejercicio, como `WordNode`, `ListNode` o `Interval`, a archivos del mismo paquete cuando proceda. Sigue `WordNode.java` para tipos auxiliares con visibilidad de paquete. No crees una biblioteca global de nodos ni dependencias entre ejercicios sin una necesidad expresa.
- Usa cuatro espacios, clases y archivos con nombres coincidentes y las bibliotecas estándar de Java. Consulta la versión configurada antes de usar APIs nuevas; la referencia inicial es Java 17. No añadas frameworks, Lombok ni cambios en Gradle para estos ejercicios.
- Mantén comentarios explicativos en inglés, como los existentes. Incluye la idea y las complejidades temporal y espacial de cada enfoque cuando aporten información, comprobando que describan el código real.

## Fidelidad y corrección

Traslada los distintos enfoques del capítulo, no solo el más rápido. Distingue implementaciones completas, pseudocódigo y análisis: un bloque marcado `java` puede contener solo instrucciones en lenguaje natural, como la sección 6.2.

El libro contiene errores y ejemplos obsoletos. En particular, señala una solución incorrecta en `3Sum`, otra en `Triangle` y una variante deprecada en `Minimum Size Subarray Sum`. No presentes esas versiones como soluciones correctas. Conserva su intención didáctica mediante una corrección explicada o una nota sobre por qué se omite la variante defectuosa; informa de esa decisión en la entrega. Una propuesta válida descrita solo en texto puede implementarse, respetando sus precondiciones y señalando que se ha desarrollado desde la explicación.

Corrige artefactos de conversión, imports ausentes y fallos que impidan cumplir el enunciado. Comprueba índices, desbordamientos, duplicados y restricciones del problema. No añadas políticas arbitrarias para entradas inválidas si el enunciado ya las excluye. No aproveches un traslado para refactorizar otros ejercicios existentes.

## Verificar y entregar

- Compila los cambios. Usa el wrapper del proyecto: `./gradlew compileJava`; ejecuta `./gradlew test` cuando se añadan o afecten pruebas.
- Ejecuta los `Main` nuevos o modificados con `java -cp build/classes/java/main Book.<ProblemName>.Main` y contrasta la salida con el resultado esperado. El proyecto no tiene configurada una tarea `run` del plugin `application`.
- Para cada alternativa, comprueba al menos el ejemplo del libro y casos relevantes que puedan revelar fallos: duplicados, extremos, tamaños mínimos, ausencia de solución o límites numéricos según el contrato. Añade pruebas JUnit en `src/test/java/Book/<ProblemName>/` cuando la complejidad o el riesgo lo justifique; no añadas dependencias de pruebas nuevas sin necesidad.
- Cuando compares alternativas que mutan arrays, matrices, listas o conjuntos, proporciona a cada una datos independientes. En estructuras anidadas, una copia superficial puede compartir datos mutables. Verifica también los efectos sobre la entrada exigidos por el problema.
- Si falla la compilación general por un problema previo ajeno al cambio, informa del fallo y verifica los paquetes afectados de forma aislada con `javac -d <directorio-temporal> <archivos-del-paquete>` y sus ejemplos. Distingue esa verificación de una compilación global satisfactoria.
- Revisa `git diff --check` y los archivos nuevos. Informa de capítulos y variantes añadidos, verificaciones realizadas, correcciones respecto al texto y pendientes reales. No declares completado todo el libro sin contrastar otra vez el inventario con las implementaciones.
