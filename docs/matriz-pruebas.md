# Matriz de pruebas – SIGAC-UTA

Generada con `java -cp out pruebas.PruebasSIGAC --md`. Cubre pruebas **normales** (caso integrador de la guía), **extremas** y **erróneas**.

| ID | Tipo | Prueba | Resultado esperado | Estado |
|---|---|---|---|---|
| N01 | normal | Inorden del ABB con las 7 matrículas | [20, 30, 40, 50, 60, 70, 80] | ✅ Aprobada |
| N02 | normal | Preorden del ABB | [50, 30, 20, 40, 70, 60, 80] | ✅ Aprobada |
| N03 | normal | Posorden del ABB | [20, 40, 30, 60, 80, 70, 50] | ✅ Aprobada |
| N04 | normal | Eliminar 30 (dos hijos) conserva el inorden ordenado | [20, 40, 50, 60, 70, 80] | ✅ Aprobada |
| N05 | normal | Preorden tras eliminar 30 (sucesor inorden = 40 ocupa su lugar) | [50, 40, 20, 70, 60, 80] | ✅ Aprobada |
| N06 | normal | Eliminar 30 lo quita de vector, lista, ABB y árbol académico | se cumple la condición | ✅ Aprobada |
| N07 | normal | Cola FIFO: la primera atendida es la solicitud #1 | 1 | ✅ Aprobada |
| N08 | normal | Cola FIFO: la segunda atendida es la solicitud #2 | 2 | ✅ Aprobada |
| N09 | normal | Cola FIFO: la tercera atendida es la solicitud #3 | 3 | ✅ Aprobada |
| N10 | normal | Deshacer (1.ª): se revierte el último registro (90) | se cumple la condición | ✅ Aprobada |
| N11 | normal | Deshacer (2.ª): vuelve la matrícula 30 eliminada | se cumple la condición | ✅ Aprobada |
| N12 | normal | Tras recuperar 30 el inorden vuelve a tener las 7 matrículas | [20, 30, 40, 50, 60, 70, 80] | ✅ Aprobada |
| N13 | normal | BFS desde PC1 | [PC1, SW1, PC3, SRV1, PC2] | ✅ Aprobada |
| N14 | normal | DFS desde PC1 | [PC1, SW1, SRV1, PC2, PC3] | ✅ Aprobada |
| N15 | normal | PC4 no es alcanzable desde PC1 | [PC4] | ✅ Aprobada |
| N16 | normal | Recomendaciones para Ana: Diego (2) y luego Elena (1) | [Diego (2 amigos en común), Elena (1 amigo en común)] | ✅ Aprobada |
| N17 | normal | Tras eliminar PC1→SW1, BFS desde PC1 | [PC1, PC3] | ✅ Aprobada |
| N18 | normal | Tras eliminar PC1→SW1, no alcanzables desde PC1 | [SW1, SRV1, PC2, PC4] | ✅ Aprobada |
| N19 | normal | Árbol académico: 1 universidad + 1 facultad + 1 carrera + 7 estudiantes | 10 | ✅ Aprobada |
| N20 | normal | Altura del árbol académico (aristas) | 3 | ✅ Aprobada |
| N21 | normal | Preorden del árbol general (primeros nodos) | [Universidad Técnica de Ambato, FISEI, Ingeniería en Software, 50 - Estudiante 50 | ✅ Aprobada |
| N22 | normal | Buscar matrícula 60 funciona en vector, lista y ABB | se cumple la condición | ✅ Aprobada |
| N23 | normal | Comparación: para la matrícula 80 el ABB usa menos comparaciones que el vector (3 vs 7) | se cumple la condición | ✅ Aprobada |
| N24 | normal | Amistad es simétrica: Beto aparece entre los amigos de Ana y Ana entre los de Beto | se cumple la condición | ✅ Aprobada |
| N25 | normal | Retirar SW1 elimina también la arista entrante PC1→SW1 (BFS desde PC1) | [PC1, PC3] | ✅ Aprobada |
| E01 | extrema | ABB vacío: buscar → null, eliminar → false, inorden → [] | se cumple la condición | ✅ Aprobada |
| E02 | extrema | ABB con un solo nodo: se elimina y queda vacío | se cumple la condición | ✅ Aprobada |
| E03 | extrema | Eliminar la raíz (50) con dos hijos: sucesor 60 pasa a ser la raíz; preorden | [60, 30, 20, 40, 70, 80] | ✅ Aprobada |
| E04 | extrema | ABB degenerado (inserción ascendente 1..5): altura 5 y 5 comparaciones para buscar 5 | se cumple la condición | ✅ Aprobada |
| E05 | extrema | BFS desde el vértice aislado PC4 | [PC4] | ✅ Aprobada |
| E06 | extrema | Desde PC4 todo lo demás es inalcanzable | [PC1, SW1, SRV1, PC2, PC3] | ✅ Aprobada |
| E07 | extrema | Usuario sin amigos no recibe recomendaciones | [] | ✅ Aprobada |
| E08 | extrema | Si todos son amigos directos no hay recomendaciones (se excluyen amigos directos) | [] | ✅ Aprobada |
| E09 | extrema | El vector crece más allá de su capacidad inicial (100 elementos) | se cumple la condición | ✅ Aprobada |
| E10 | extrema | Cola vaciada por completo y reutilizada conserva el orden | se cumple la condición | ✅ Aprobada |
| E11 | extrema | Pila: último en entrar, primero en salir | se cumple la condición | ✅ Aprobada |
| E12 | extrema | Lista enlazada: eliminar la cola y volver a agregar mantiene el enlace | [1, 2, 4] | ✅ Aprobada |
| R01 | errónea | Registrar una matrícula duplicada (50) | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R02 | errónea | Registrar un estudiante nulo | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R03 | errónea | Crear estudiante con matrícula 0 | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R04 | errónea | Crear estudiante con nombre vacío | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R05 | errónea | Eliminar una matrícula inexistente (999) | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R06 | errónea | Buscar una matrícula inexistente devuelve null (sin romper) | se cumple la condición | ✅ Aprobada |
| R07 | errónea | Solicitud de un estudiante inexistente | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R08 | errónea | Solicitud de un equipo inexistente | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R09 | errónea | Solicitud con motivo vacío | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R10 | errónea | Atender con la cola vacía | lanza IllegalStateException con mensaje | ✅ Aprobada |
| R11 | errónea | Deshacer con el historial vacío | lanza IllegalStateException con mensaje | ✅ Aprobada |
| R12 | errónea | Conectar con un equipo inexistente | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R13 | errónea | Conectar una arista duplicada (PC1→SW1) | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R14 | errónea | Conectar un equipo consigo mismo (lazo) | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R15 | errónea | Conectar con peso no positivo | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R16 | errónea | Agregar un equipo duplicado | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R17 | errónea | BFS desde un origen inexistente | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R18 | errónea | BFS con origen nulo | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R19 | errónea | Eliminar una arista que no existe devuelve false (sin romper) | se cumple la condición | ✅ Aprobada |
| R20 | errónea | Amistad de un usuario consigo mismo | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R21 | errónea | Amistad duplicada (Ana-Beto) | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R22 | errónea | Amistad con un usuario inexistente | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R23 | errónea | Recomendar a un usuario inexistente | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R24 | errónea | Pila rechaza elementos nulos | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R25 | errónea | Cola rechaza elementos nulos | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R26 | errónea | Desapilar una pila vacía | lanza IllegalStateException con mensaje | ✅ Aprobada |
| R27 | errónea | Vector fuera de rango | lanza IndexOutOfBoundsException con mensaje | ✅ Aprobada |
| R28 | errónea | Árbol general: agregar hijo a un padre inexistente | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R29 | errónea | Árbol general: eliminar la raíz | lanza IllegalArgumentException con mensaje | ✅ Aprobada |
| R30 | errónea | Un registro duplicado fallido no corrompe el ABB (se mantiene una sola copia de 90) | [20, 30, 40, 50, 60, 70, 80, 90] | ✅ Aprobada |


Total: 67 | Aprobadas: 67 | Fallidas: 0

## Capturas de evidencia

Las capturas deben estar en `docs/capturas/`.

**1. Pruebas automatizadas (67 casos aprobados)**

![Pruebas automatizadas](capturas/01-pruebas-automatizadas.png)

**2. ABB: recorrido inorden de las 7 matrículas (20, 30, 40, 50, 60, 70, 80)**

![ABB inorden](capturas/02-abb-inorden.png)

**3. ABB: eliminación de la matrícula 30 conservando el orden**

![Eliminar 30](capturas/03-abb-eliminar-30.png)

**4. Solicitudes FIFO (registro y atención en orden de llegada)**

![Cola FIFO](capturas/04-solicitudes-fifo.png)

**5. Historial LIFO (deshacer las dos últimas operaciones)**

![Pila LIFO](capturas/05-historial-lifo.png)

**6. BFS desde PC1 con PC4 no alcanzable**

![BFS y no alcanzables](capturas/06-bfs-pc4-no-alcanzable.png)

**7. Recomendaciones para Ana (Diego con 2 amigos en común, Elena con 1)**

![Recomendaciones](capturas/07-recomendaciones-ana.png)

**8. Eliminación de una arista y conectividad actualizada**

![Eliminar arista](capturas/08-eliminar-arista.png)

**9. Validaciones (matrícula duplicada, equipo inexistente, cola vacía)**

![Validaciones](capturas/09-validaciones.png)
