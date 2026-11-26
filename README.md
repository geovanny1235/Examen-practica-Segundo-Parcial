# SIGAC-UTA – Sistema Inteligente de Gestión Académica y Conectividad

Práctica integradora de **Estructura de Datos** (Ingeniería en Software, FISEI – Universidad Técnica de Ambato).
Proyecto en **Java** sin librerías externas: todas las estructuras (lista, vector, pila, cola, árbol general, ABB y grafo) están implementadas desde cero. No se usa `TreeMap`, `TreeSet` ni librerías de grafos.

**Autor:** Héctor Geovanny Villacis Jiménez (trabajo individual).
**Usuario de GitHub:** [`geovanny1235`](https://github.com/geovanny1235)
**Repositorio:** <https://github.com/geovanny1235/Examen-practica-Segundo-Parcial.git>

## Estructura

```
src/
├── modelo/        Estudiante, Solicitud, Operacion, Recomendacion
├── estructuras/   ListaEnlazada, VectorDinamico, Pila, Cola, ABB, ArbolGeneral, Grafo
├── servicios/     GestionEstudiantes, OrganizacionAcademica, ServicioSolicitudes,
│                  RedLaboratorios, RedSocial, SigacSistema (fachada)
├── pruebas/       PruebasSIGAC
└── app/           Main (menú de consola)
docs/              matriz-pruebas.md, contribuciones.md, capturas/ (9 imágenes)
```

## Compilar y ejecutar (JDK 11 o superior)

```bash
# Compilar (desde la raíz del proyecto)
javac -encoding UTF-8 -d out $(find src -name "*.java")      # Linux / macOS
# Windows (PowerShell):  javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName

# Ejecutar el menú
java -Dfile.encoding=UTF-8 -cp out app.Main

# Ejecutar las pruebas (67 casos: normales, extremas y erróneas)
java -Dfile.encoding=UTF-8 -cp out pruebas.PruebasSIGAC

# Regenerar la matriz de pruebas en Markdown
java -Dfile.encoding=UTF-8 -cp out pruebas.PruebasSIGAC --md > docs/matriz-pruebas.md
```

En Windows también puede hacer doble clic en:

- `ejecutar.bat`: compila y abre el menú.
- `ejecutar-pruebas.bat`: compila y ejecuta las 67 pruebas.

### Desde Visual Studio Code

Con la carpeta del proyecto abierta:

- `Ctrl+Shift+B` compila (`Compilar SIGAC`).
- `Ctrl+Shift+P` → **Tasks: Run Task** → **Ejecutar menú SIGAC** compila y abre el menú.
- `Ctrl+Shift+P` → **Tasks: Run Task** → **Ejecutar pruebas SIGAC** compila y ejecuta las pruebas.
- Si tienes instalado **Extension Pack for Java**, también puedes usar `F5` con las configuraciones `SIGAC-UTA Main` y `SIGAC-UTA Pruebas`.

Solo vuelve a compilar si cambias el código; para abrir el menú otra vez basta `java -Dfile.encoding=UTF-8 -cp out app.Main`.

## Uso del menú

El menú principal está organizado por módulos (M1 a M5) y cada módulo tiene su submenú con la opción **0. Volver**. La salida es texto simple, sin colores ni caracteres decorativos: las acciones muestran `OK:`, `Error:` o un mensaje informativo, y las listas se presentan en columnas alineadas.

**Demostración rápida:** en el menú principal elija la opción **6** (carga el caso integrador) y recorra los submenús:

| Qué probar | Ruta del menú |
|---|---|
| Inorden / preorden / posorden del ABB | 3 → 2 |
| Eliminar la matrícula 30 | 1 → 4 |
| Solicitudes FIFO y deshacer LIFO | 2 → 1, 2 → 2, 2 → 4 |
| BFS desde PC1 y PC4 no alcanzable | 4 → 2 y 4 → 4 |
| Recomendaciones para Ana | 5 → 4 |
| Eliminar una arista y ver la conectividad | 4 → 7, luego 4 → 4 |

## Decisiones de diseño (para que las pruebas sean reproducibles)

| Tema | Decisión |
|---|---|
| Orden de inserción de vecinos | Cada arista se agrega **al final** de la lista de adyacencia; BFS y DFS visitan vecinos en ese orden. |
| Dirección de aristas | **Red de laboratorios: dirigida** (`PC1 → SW1` no implica `SW1 → PC1`). **Red social: no dirigida** (la amistad es simétrica; se guarda en ambos sentidos). |
| Pesos | Laboratorio: latencia (entero positivo). Red social: peso 1. No se permiten lazos ni aristas duplicadas. |
| Eliminación en el ABB | Sin hijos: se quita. Un hijo: el hijo lo reemplaza. **Dos hijos: se reemplaza por el sucesor inorden** (mínimo del subárbol derecho). Ej.: al eliminar 30 lo reemplaza 40. |
| Eliminar un vértice | Se eliminan también las **aristas entrantes** de los demás vértices. |
| Desempate en recomendaciones | Más amigos en común primero; si empatan, orden alfabético. |
| Historial (pila) | Son reversibles `REGISTRO` y `ELIMINACION` de estudiantes. La carga del caso integrador no entra al historial. |
| Integración | `GestionEstudiantes` mantiene sincronizados vector, lista enlazada, ABB y árbol académico; las solicitudes validan contra los estudiantes y los equipos reales de la red. |
| Limitación conocida | Las etiquetas del árbol académico son únicas: dos carreras con el mismo nombre en facultades distintas no pueden coexistir. |

## Caso integrador y resultados esperados

| Paso | Resultado |
|---|---|
| Inorden del ABB | `[20, 30, 40, 50, 60, 70, 80]` |
| Eliminar 30 | Inorden `[20, 40, 50, 60, 70, 80]`; preorden `[50, 40, 20, 70, 60, 80]` |
| 3 solicitudes FIFO | Se atienden en orden #1, #2, #3 |
| 2 deshacer (LIFO) | Se revierten las dos últimas operaciones reversibles |
| BFS desde PC1 | `[PC1, SW1, PC3, SRV1, PC2]`; no alcanzable: `[PC4]` |
| DFS desde PC1 | `[PC1, SW1, SRV1, PC2, PC3]` |
| Recomendar a Ana | Diego (2 amigos en común), Elena (1) |
| Eliminar PC1→SW1 | BFS desde PC1 `[PC1, PC3]`; no alcanzables `[SW1, SRV1, PC2, PC4]` |

## Complejidad temporal de operaciones clave

| Operación | Complejidad | Nota |
|---|---|---|
| Búsqueda secuencial (vector / lista) | O(n) | Recorre hasta encontrar la matrícula. |
| Búsqueda / inserción / eliminación en ABB | O(h) | h ≈ log n en promedio; O(n) si el árbol queda degenerado. |
| `apilar` / `desapilar` / `encolar` / `desencolar` | O(1) | Nodos enlazados con puntero a la cima / frente y fin. |
| `VectorDinamico.agregar` | O(1) amortizado | Duplica capacidad al llenarse. |
| `VectorDinamico.eliminarEn` | O(n) | Desplaza los elementos siguientes. |
| BFS y DFS | O(V + E) | Cada vértice y arista se procesan una vez. |
| Eliminar arista | O(grado) | Recorre la lista de adyacencia del origen (y del destino si no es dirigido). |
| Eliminar vértice | O(V + E) | Quita las aristas entrantes de todos los demás. |
| Recomendar contactos | O(Σ grado(amigos) · k) | k = candidatos distintos; luego ordenamiento por inserción O(k²). |

**Comparación de búsquedas (matrícula 80 en el caso integrador):** vector 7 comparaciones, lista enlazada 7, ABB 3.

## Correspondencia con la rúbrica

| Criterio | Dónde está |
|---|---|
| M1 Vectores y listas | `VectorDinamico`, `ListaEnlazada`, `GestionEstudiantes` |
| M2 Pilas y colas | `Pila`, `Cola`, `GestionEstudiantes.deshacer`, `ServicioSolicitudes` |
| M3 Árbol general y ABB | `ArbolGeneral`, `OrganizacionAcademica`, `ABB` |
| M4 Grafos | `Grafo`, `RedLaboratorios` |
| M5 Recomendaciones | `RedSocial.recomendar` |
| M6 Integración y pruebas | `Main`, `SigacSistema`, `PruebasSIGAC`, `docs/matriz-pruebas.md` |
| GitHub | `docs/contribuciones.md` |

## Evidencia de pruebas

La matriz completa con resultados y capturas está en [`docs/matriz-pruebas.md`](docs/matriz-pruebas.md). Las 9 imágenes se guardan en `docs/capturas/`:

| Captura | Evidencia |
|---|---|
| [`01-pruebas-automatizadas.png`](docs/capturas/01-pruebas-automatizadas.png) | 67/67 pruebas aprobadas |
| [`02-abb-inorden.png`](docs/capturas/02-abb-inorden.png) | Recorridos del ABB (preorden, inorden, posorden) |
| [`03-abb-eliminar-30.png`](docs/capturas/03-abb-eliminar-30.png) | Eliminación de la matrícula 30 y recorridos resultantes |
| [`04-solicitudes-fifo.png`](docs/capturas/04-solicitudes-fifo.png) | Atención de solicitudes en orden FIFO |
| [`05-historial-lifo.png`](docs/capturas/05-historial-lifo.png) | Historial y deshacer en orden LIFO |
| [`06-bfs-pc4-no-alcanzable.png`](docs/capturas/06-bfs-pc4-no-alcanzable.png) | BFS desde PC1 y PC4 no alcanzable |
| [`07-recomendaciones-ana.png`](docs/capturas/07-recomendaciones-ana.png) | Recomendaciones para Ana |
| [`08-eliminar-arista.png`](docs/capturas/08-eliminar-arista.png) | Eliminación de PC1→SW1 y conectividad resultante |
| [`09-validaciones.png`](docs/capturas/09-validaciones.png) | Mensajes de error ante entradas inválidas |

El detalle de la participación y los commits está en [`docs/contribuciones.md`](docs/contribuciones.md).
