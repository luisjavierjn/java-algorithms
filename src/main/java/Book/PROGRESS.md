# Cobertura de los algoritmos del libro

Fuente principal: [JAVA_Coding_Interview_Questions.md](../../../../docs/JAVA_Coding_Interview_Questions_Markdown/JAVA_Coding_Interview_Questions.md).
Referencia original: [PDF del libro](<../../../../docs/JAVA_Coding_Interview_Questions_Markdown/JAVA Coding Interview Questions With Solution.pdf>).
Convenciones: [book-algorithms](../../../../.agents/skills/book-algorithms/SKILL.md).

Las fuentes y sus ilustraciones están en `docs/JAVA_Coding_Interview_Questions_Markdown/`,
separadas de las implementaciones Java de `Book`.

Los 120 capítulos tienen implementación y un `Main.java` ejecutable en su propio paquete.
Se añadieron los 114 capítulos pendientes y se desarrolló la segunda propuesta de la mediana,
conservando la API estática existente. Las variantes de los capítulos 1–5 se conservaron.
Las clases auxiliares y las interfaces `Strategy` pertenecen al paquete de cada ejercicio.

## Verificación

- Compilación limpia del proyecto y 395 pruebas JUnit, sin fallos ni pruebas omitidas, con Java 17.
- Ejecución de los 120 `Main` sin errores. Los resultados esperados se contrastan en las pruebas de cada paquete.
- Ejemplos y casos límite por paquete para los 120 capítulos, incluidos los seis ejercicios originales.
  Sus suites cubren todas las estrategias, entradas generadas, grafos de palabras, Unicode,
  divisiones con signo y la API estática original de la mediana.
- Comparaciones con enumeración exhaustiva o referencias independientes para selección, 3Sum,
  subarrays, subcadenas, búsquedas, expresiones regulares, histogramas, rectángulos y cuadrados,
  triángulos, mediana, islas, caché LRU y consultas de sumas. Las entradas generadas usan semillas fijas.
- Pruebas de identidad y copia profunda de nodos, efectos sobre arrays, restauración del tablero
  y llamadas sucesivas a la misma instancia.

Las pruebas están en [src/test/java/Book](../../../test/java/Book/).
Para repetirlas desde la raíz:

```bash
./gradlew clean test
java -cp build/classes/java/main Book.ThreeSum.Main
```

Usa el mismo JDK para Gradle y para ejecutar los ejemplos. `.tool-versions` declara Java 17;
si `JAVA_HOME` apunta a otra instalación, selecciónala al ejecutar el wrapper. En este entorno
la comprobación se realizó con:

```bash
JAVA_HOME=/home/luisj/.asdf/installs/java/temurin-17.0.18+8 ./gradlew clean test
```

## Adaptaciones respecto al libro

- **6:** `MedianComparison` desarrolla la explicación sin código de 6.2 para arrays de igual
  longitud; con longitudes distintas delega en la selección de 6.1. Se evita desbordar al
  promediar enteros y al calcular el punto de partición. Se conservan `Main.findKth` y
  `Main.findMedianSortedArrays`.
- **10, 12–17, 23, 25, 33 y 120:** comparaciones, complementos, sumas y medias usan cálculos
  ampliados donde un desbordamiento alteraría el resultado. El comparador de intervalos evita restas.
- **15.1:** la versión cúbica conserva resultados independientes y elimina tripletas repetidas;
  ya no reutiliza una lista que después se vacía.
- **18, 23, 24 y 26:** se corrigen cadenas con solo espacios, subarrays de un elemento,
  arrays vacíos y caracteres sin inicializar; la cadena vacía es un palíndromo válido.
- **30.1:** la propagación de costes de arriba hacia abajo recorre las columnas en sentido
  inverso para conservar los costes de los padres antes de sobrescribirlos.
- **34:** `InPlace` compacta el prefijo válido y devuelve su longitud; no hace falta reducir
  físicamente el array. `CopyArray` y `CountUnique` se conservan como variantes didácticas
  con contratos distintos; por eso no comparten una interfaz `Strategy`.
- **35.1:** la variante inicial también compacta los valores retenidos, en lugar de limitarse
  a contar eliminaciones.
- **36:** la variante de marcas admite todos los valores de `char`, en lugar de indexar solo 256 posiciones.
- **37:** las APIs de dos caracteres y de `k` caracteres se conservan separadas.
- **39 y 47:** se manejan el objetivo vacío y los candidatos de mayoría aún no inicializados.
- **61:** dos búsquedas binarias sustituyen el recorrido lineal de duplicados para cumplir `O(log n)`.
- **62:** se corrige la evaluación de signos unarios al principio y dentro de paréntesis.
- **64:** la expansión por centros comprueba prefijos palíndromos pares e impares,
  incluidos casos como `bbb` y `bbbbbcc`.
- **75:** el comparador de frecuencias desempata por valor y devuelve cero para claves iguales.
- **83:** se usa la variante auxiliar corregida del propio libro, que copia el resultado sobre
  la matriz original. Se omite el fragmento anterior que solo reasigna una referencia local.
- **89:** añadir una celda que ya era tierra no incrementa el número de islas ni reinicia su padre.
- **93–94:** el backtracking restaura las celdas tanto al encontrar una palabra como al fallar.
  La búsqueda con trie reinicia sus resultados entre llamadas.
- **97:** el DFS comienza en longitud uno y reinicia el máximo en cada llamada.
- **98:** `isFull` informa de capacidad agotada y `push` devuelve si la inserción tuvo éxito.
- **102:** las dos soluciones realizan copias profundas; el fragmento alternativo de separación
  de listas de 102.1 describe el mismo enfoque y no se cuenta como un tercer algoritmo.
- **108–109:** una caché de capacidad cero permanece vacía; la intersección de listas compara
  identidad de nodos, no igualdad de valores.
- **118:** se conserva la cola circular y se exponen sus operaciones para poder usarla desde otras clases.

Se han quitado artefactos de conversión e instrucciones de demostración incrustadas en las soluciones.
El Markdown y el PDF originales no se han modificado.

## Variantes didácticas y límites

Las alternativas exhaustivas se mantienen para estudiar y comparar enfoques. Los DFS de
`MinimumPathSum`, `UniquePaths`, `WordSearchII` y `LongestIncreasingPathInAMatrix` pueden
ser demasiado lentos con entradas grandes; utiliza sus alternativas optimizadas.
El flood fill recursivo de `SurroundedRegions` puede agotar la pila en regiones grandes;
la alternativa BFS evita esa profundidad recursiva. `DeprecatedSlidingWindow` conserva
la variante que el libro marca como menos legible. Estas limitaciones no se presentan
como variantes pendientes de implementar.

## Inventario por capítulo

“Verificado” indica compilación, ejecución del ejemplo y pruebas funcionales; no constituye
una demostración formal para todas las entradas posibles. No quedan capítulos pendientes
de traslado dentro de los 120 capítulos de esta fuente.

| Capítulo | Ejercicio / paquete | Clases de solución | Estado |
| --- | --- | --- | --- |
| 1 | [Rotate Array in Java](RotateArray/Main.java) | `IntermediateArray`, `BubbleRotate`, `Reversal` | Verificado |
| 2 | [Evaluate Reverse Polish Notation](EvaluateReversePolishNotation/Main.java) | `NaiveApproach`, `AcceptedSolution` | Verificado |
| 3 | [Isomorphic Strings](IsomorphicStrings/Main.java) | `JavaSolution` | Verificado |
| 4 | [Word Ladder](WordLadder/Main.java) | `Solution` | Verificado |
| 5 | [Word Ladder II](WordLadderII/Main.java) | `Solution` | Verificado |
| 6 | [Median of Two Sorted Arrays](MedianOfTwoSortedArrays/Main.java) | `KthElement`, `MedianComparison` | Verificado |
| 7 | [Kth Largest Element in an Array](KthLargestElementInAnArray/Main.java) | `Sorting`, `QuickSelect`, `Heap` | Verificado |
| 8 | [Wildcard Matching](WildcardMatching/Main.java) | `Solution` | Verificado |
| 9 | [Regular Expression Matching in Java](RegularExpressionMatching/Main.java) | `Recursive`, `ReadableRecursive` | Verificado |
| 10 | [Merge Intervals](MergeIntervals/Main.java) | `Solution` | Verificado |
| 11 | [Insert Interval](InsertInterval/Main.java) | `Solution` | Verificado |
| 12 | [Two Sum](TwoSum/Main.java) | `NaiveApproach`, `HashMapSolution` | Verificado |
| 13 | [Two Sum II Input array is sorted](TwoSumII/Main.java) | `Solution` | Verificado |
| 14 | [Two Sum III Data structure design](TwoSumIII/Main.java) | `TwoSum` | Verificado |
| 15 | [3Sum](ThreeSum/Main.java) | `NaiveApproach`, `TwoPointers` | Verificado |
| 16 | [4Sum](FourSum/Main.java) | `Solution` | Verificado |
| 17 | [3Sum Closest](ThreeSumClosest/Main.java) | `Solution` | Verificado |
| 18 | [String to Integer (atoi)](StringToInteger/Main.java) | `Solution` | Verificado |
| 19 | [Merge Sorted Array](MergeSortedArray/Main.java) | `RemainingElements`, `FullLength` | Verificado |
| 20 | [Valid Parentheses](ValidParentheses/Main.java) | `Solution` | Verificado |
| 21 | [Longest Valid Parentheses](LongestValidParentheses/Main.java) | `Solution` | Verificado |
| 22 | [Implement strStr()](ImplementStrStr/Main.java) | `NaiveApproach`, `KMP` | Verificado |
| 23 | [Minimum Size Subarray Sum](MinimumSizeSubarraySum/Main.java) | `SlidingWindow`, `DeprecatedSlidingWindow` | Verificado |
| 24 | [Search Insert Position](SearchInsertPosition/Main.java) | `LinearSearch`, `BinarySearch` | Verificado |
| 25 | [Longest Consecutive Sequence](LongestConsecutiveSequence/Main.java) | `Solution` | Verificado |
| 26 | [Valid Palindrome](ValidPalindrome/Main.java) | `NaiveApproach`, `UsingStack`, `TwoPointers` | Verificado |
| 27 | [ZigZag Conversion](ZigZagConversion/Main.java) | `Solution` | Verificado |
| 28 | [Add Binary](AddBinary/Main.java) | `Solution` | Verificado |
| 29 | [Length of Last Word](LengthOfLastWord/Main.java) | `Solution` | Verificado |
| 30 | [Triangle](Triangle/Main.java) | `TopDown`, `BottomUp` | Verificado |
| 31 | [Contains Duplicate](ContainsDuplicate/Main.java) | `Solution` | Verificado |
| 32 | [Contains Duplicate II](ContainsDuplicateII/Main.java) | `MinimumGap`, `HashMapSolution` | Verificado |
| 33 | [Contains Duplicate III](ContainsDuplicateIII/Main.java) | `OrderedSet`, `SortedSubset` | Verificado |
| 34 | [Remove Duplicates from Sorted Array](RemoveDuplicatesFromSortedArray/Main.java) | `InPlace`, `CopyArray`, `CountUnique` | Verificado |
| 35 | [Remove Duplicates from Sorted Array II](RemoveDuplicatesFromSortedArrayII/Main.java) | `NaiveApproach`, `CorrectSolution`, `TwoPointers` | Verificado |
| 36 | [Longest Substring Without Repeating Characters](LongestSubstringWithoutRepeatingCharacters/Main.java) | `FlagWindow`, `RestartingHashMap` | Verificado |
| 37 | [Longest Substring Which Contains 2 Unique Characters](LongestSubstringWithTwoDistinctCharacters/Main.java) | `TwoDistinct`, `KDistinct` | Verificado |
| 38 | [Substring with Concatenation of All Words](SubstringWithConcatenationOfAllWords/Main.java) | `Solution` | Verificado |
| 39 | [Minimum Window Substring](MinimumWindowSubstring/Main.java) | `Solution` | Verificado |
| 40 | [Reverse Words in a String](ReverseWordsInAString/Main.java) | `Solution` | Verificado |
| 41 | [Find Minimum in Rotated Sorted Array](FindMinimumInRotatedSortedArray/Main.java) | `Recursive`, `Iterative` | Verificado |
| 42 | [Find Minimum in Rotated Sorted Array II](FindMinimumInRotatedSortedArrayII/Main.java) | `Solution` | Verificado |
| 43 | [Search in Rotated Sorted Array](SearchInRotatedSortedArray/Main.java) | `Recursive`, `Iterative` | Verificado |
| 44 | [Search in Rotated Sorted Array II](SearchInRotatedSortedArrayII/Main.java) | `Solution` | Verificado |
| 45 | [Min Stack](MinStack/Main.java) | `MinStack` | Verificado |
| 46 | [Majority Element](MajorityElement/Main.java) | `SortedCounter`, `Sorting`, `MajorityVote` | Verificado |
| 47 | [Majority Element II](MajorityElementII/Main.java) | `Counter`, `MajorityVote` | Verificado |
| 48 | [Remove Element](RemoveElement/Main.java) | `Solution` | Verificado |
| 49 | [Largest Rectangle in Histogram](LargestRectangleInHistogram/Main.java) | `Solution` | Verificado |
| 50 | [Longest Common Prefix](LongestCommonPrefix/Main.java) | `Solution` | Verificado |
| 51 | [Largest Number](LargestNumber/Main.java) | `Solution` | Verificado |
| 52 | [Simplify Path](SimplifyPath/Main.java) | `Solution` | Verificado |
| 53 | [Compare Version Numbers](CompareVersionNumbers/Main.java) | `Solution` | Verificado |
| 54 | [Gas Station](GasStation/Main.java) | `Solution` | Verificado |
| 55 | [Pascal’s Triangle](PascalsTriangle/Main.java) | `Solution` | Verificado |
| 56 | [Pascal’s Triangle II](PascalsTriangleII/Main.java) | `Solution` | Verificado |
| 57 | [Container With Most Water](ContainerWithMostWater/Main.java) | `Solution` | Verificado |
| 58 | [Candy](Candy/Main.java) | `Solution` | Verificado |
| 59 | [Trapping Rain Water](TrappingRainWater/Main.java) | `Solution` | Verificado |
| 60 | [Count and Say](CountAndSay/Main.java) | `Solution` | Verificado |
| 61 | [Search for a Range](SearchForARange/Main.java) | `Solution` | Verificado |
| 62 | [Basic Calculator](BasicCalculator/Main.java) | `Solution` | Verificado |
| 63 | [Group Anagrams](GroupAnagrams/Main.java) | `Solution` | Verificado |
| 64 | [Shortest Palindrome](ShortestPalindrome/Main.java) | `Solution` | Verificado |
| 65 | [Rectangle Area](RectangleArea/Main.java) | `Solution` | Verificado |
| 66 | [Summary Ranges](SummaryRanges/Main.java) | `Solution` | Verificado |
| 67 | [Increasing Triplet Subsequence](IncreasingTripletSubsequence/Main.java) | `Solution` | Verificado |
| 68 | [Get Target Number Using Number List](GetTargetNumberUsingNumberList/Main.java) | `Solution` | Verificado |
| 69 | [Reverse Vowels of a String](ReverseVowelsOfAString/Main.java) | `Solution` | Verificado |
| 70 | [Flip Game](FlipGame/Main.java) | `Solution` | Verificado |
| 71 | [Flip Game II](FlipGameII/Main.java) | `Solution` | Verificado |
| 72 | [Move Zeroes](MoveZeroes/Main.java) | `Solution` | Verificado |
| 73 | [Valid Anagram](ValidAnagram/Main.java) | `ArrayCounting`, `HashMapCounting` | Verificado |
| 74 | [Group Shifted Strings](GroupShiftedStrings/Main.java) | `Solution` | Verificado |
| 75 | [Top K Frequent Elements](TopKFrequentElements/Main.java) | `Solution` | Verificado |
| 76 | [Find Peak Element](FindPeakElement/Main.java) | `Solution` | Verificado |
| 77 | [Word Pattern](WordPattern/Main.java) | `Solution` | Verificado |
| 78 | [Set Matrix Zeroes](SetMatrixZeroes/Main.java) | `Solution` | Verificado |
| 79 | [Spiral Matrix](SpiralMatrix/Main.java) | `Iterative`, `Recursive` | Verificado |
| 80 | [Spiral Matrix II](SpiralMatrixII/Main.java) | `Solution` | Verificado |
| 81 | [Search a 2D Matrix](SearchA2DMatrix/Main.java) | `Solution` | Verificado |
| 82 | [Search a 2D Matrix II](SearchA2DMatrixII/Main.java) | `DivideAndConquer`, `Staircase` | Verificado |
| 83 | [Rotate Image](RotateImage/Main.java) | `IntermediateArray`, `InPlace` | Verificado |
| 84 | [Valid Sudoku](ValidSudoku/Main.java) | `Solution` | Verificado |
| 85 | [Minimum Path Sum](MinimumPathSum/Main.java) | `DepthFirstSearch`, `DynamicProgramming` | Verificado |
| 86 | [Unique Paths](UniquePaths/Main.java) | `DepthFirstSearch`, `DynamicProgramming` | Verificado |
| 87 | [Unique Paths II](UniquePathsII/Main.java) | `Solution` | Verificado |
| 88 | [Number of Islands](NumberOfIslands/Main.java) | `Solution` | Verificado |
| 89 | [Number of Islands II](NumberOfIslandsII/Main.java) | `Solution` | Verificado |
| 90 | [Surrounded Regions](SurroundedRegions/Main.java) | `DepthFirstSearch`, `BreadthFirstSearch` | Verificado |
| 91 | [Maximal Rectangle](MaximalRectangle/Main.java) | `Solution` | Verificado |
| 92 | [Maximal Square](MaximalSquare/Main.java) | `Solution` | Verificado |
| 93 | [Word Search](WordSearch/Main.java) | `Solution` | Verificado |
| 94 | [Word Search II](WordSearchII/Main.java) | `DepthFirstSearch`, `TrieSolution` | Verificado |
| 95 | [Integer Break](IntegerBreak/Main.java) | `DynamicProgramming`, `Regularities` | Verificado |
| 96 | [Range Sum Query 2D Immutable](RangeSumQuery2DImmutable/Main.java) | `NumMatrix` | Verificado |
| 97 | [Longest Increasing Path in a Matrix](LongestIncreasingPathInAMatrix/Main.java) | `DepthFirstSearch`, `MemoizedDFS` | Verificado |
| 98 | [Implement a Stack Using an Array in Java](ImplementStackUsingArray/Main.java) | `Stack` | Verificado |
| 99 | [Add Two Numbers](AddTwoNumbers/Main.java) | `Solution` | Verificado |
| 100 | [Reorder List](ReorderList/Main.java) | `Solution` | Verificado |
| 101 | [Linked List Cycle](LinkedListCycle/Main.java) | `Solution` | Verificado |
| 102 | [Copy List with Random Pointer](CopyListWithRandomPointer/Main.java) | `Interleaving`, `HashMapSolution` | Verificado |
| 103 | [Merge Two Sorted Lists](MergeTwoSortedLists/Main.java) | `Solution` | Verificado |
| 104 | [Odd Even Linked List](OddEvenLinkedList/Main.java) | `Solution` | Verificado |
| 105 | [Remove Duplicates from Sorted List](RemoveDuplicatesFromSortedList/Main.java) | `Iterative`, `TwoPointers` | Verificado |
| 106 | [Remove Duplicates from Sorted List II](RemoveDuplicatesFromSortedListII/Main.java) | `Solution` | Verificado |
| 107 | [Partition List](PartitionList/Main.java) | `Solution` | Verificado |
| 108 | [LRU Cache](LRUCache/Main.java) | `LRUCache` | Verificado |
| 109 | [Intersection of Two Linked Lists](IntersectionOfTwoLinkedLists/Main.java) | `Solution` | Verificado |
| 110 | [Remove Linked List Elements](RemoveLinkedListElements/Main.java) | `Solution` | Verificado |
| 111 | [Swap Nodes in Pairs](SwapNodesInPairs/Main.java) | `Solution` | Verificado |
| 112 | [Reverse Linked List](ReverseLinkedList/Main.java) | `Iterative`, `Recursive` | Verificado |
| 113 | [Reverse Linked List II](ReverseLinkedListII/Main.java) | `Solution` | Verificado |
| 114 | [Remove Nth Node From End of List](RemoveNthNodeFromEndOfList/Main.java) | `TwoPasses`, `OnePass` | Verificado |
| 115 | [Implement Stack using Queues](ImplementStackUsingQueues/Main.java) | `MyStack` | Verificado |
| 116 | [Implement Queue using Stacks](ImplementQueueUsingStacks/Main.java) | `MyQueue` | Verificado |
| 117 | [Palindrome Linked List](PalindromeLinkedList/Main.java) | `ReversedCopy`, `ReverseHalf` | Verificado |
| 118 | [Implement a Queue using an Array in Java](ImplementQueueUsingArray/Main.java) | `Queue` | Verificado |
| 119 | [Delete Node in a Linked List](DeleteNodeInALinkedList/Main.java) | `Solution` | Verificado |
| 120 | [Moving Average from Data Stream](MovingAverageFromDataStream/Main.java) | `MovingAverage` | Verificado |
