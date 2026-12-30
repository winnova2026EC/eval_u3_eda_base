---
name: explicar-resolucion-todos
description: Analiza la implementación real de TODO 1 (Insertion Sort) y TODO 2 (búsqueda binaria iterativa) en eval_u3_eda_base, ejecuta el programa para capturar la salida real y genera explicacion_resolucion_todos.html.
---

# Skill: Explicar Resolución de TODOs (Evaluación Sumativa Unidad 3 - CDS-0202)

## Objetivo
Analizar el código fuente real del proyecto `eval_u3_eda_base`, verificar su ejecución en consola y generar un informe académico autónomo en HTML llamado `explicacion_resolucion_todos.html` en la raíz del proyecto.

## Flujo de trabajo obligatorio

### 1. Leer y analizar el código fuente real
Antes de redactar cualquier explicación o generar el HTML, lee el contenido completo de:
- `src/OrganizadorCatalogo.java`
- `src/AppEvaluacionEdaU3.java`
- `src/LoteProducto.java`
- `README.md` (si existe, para verificar los comandos oficiales de compilación y ejecución)

No supongas nombres de métodos, datos ni lógica: todo debe basarse en los archivos leídos.

### 2. Analizar y explicar TODO 1 (`ordenarPorCodigo`)
Identifica el algoritmo implementado en `ordenarPorCodigo(LoteProducto[] catalogo)` y documenta:
- **Algoritmo:** Insertion Sort (ordenamiento por inserción) ascendente usando `compareTo(...)` de `LoteProducto`.
- **Cómo funciona:** división conceptual en subarreglo ordenado y desordenado, selección de `clave`, desplazamiento hacia la derecha de elementos mayores y ubicación final en `j + 1`. Manejo de `null`, arreglo vacío o de un solo elemento.
- **Pasos de ejecución:** explica brevemente cada iteración `i` del ciclo principal.
- **Traza real en tabla:** construye una tabla paso a paso usando los **siete registros reales** definidos en `src/AppEvaluacionEdaU3.java`, mostrando al menos: iteración (`i`), elemento `clave`, desplazamientos/comparaciones realizadas y estado resultante del arreglo de códigos.

### 3. Analizar y explicar TODO 2 (`buscarPorCodigoBinaria`)
Analiza `buscarPorCodigoBinaria(LoteProducto[] catalogoOrdenado, int codigoBuscado)` y documenta:
- **Lógica de la búsqueda binaria iterativa:** precondición de arreglo ordenado, comparación mediante `compareTo(...)` de `LoteProducto` y retorno del índice o `-1`.
- **Variables de control:** explica el rol de `inicio`, `fin` y `medio = inicio + (fin - inicio) / 2` (evitando desbordamiento de enteros).
- **Traza de código existente:** tabla paso a paso buscando el código existente definido en `AppEvaluacionEdaU3.java` (ej. `360`), mostrando iteración, `inicio`, `fin`, `medio`, `catalogoOrdenado[medio]`, resultado de la comparación y acción tomada.
- **Traza de código inexistente:** tabla paso a paso buscando el código ausente definido en `AppEvaluacionEdaU3.java` (ej. `999`) hasta que `inicio > fin` y retorna `-1`.

### 4. Documentar el análisis de complejidad
Incluye una tabla comparativa o secciones claras con la complejidad temporal y espacial de ambos algoritmos:
- **Insertion Sort (`TODO 1`):**
  - Mejor caso: `O(n)` (arreglo ya ordenado)
  - Caso promedio: `O(n²)`
  - Peor caso: `O(n²)` (arreglo en orden inverso)
  - Complejidad espacial: `O(1)` (in-place)
- **Búsqueda binaria iterativa (`TODO 2`):**
  - Mejor caso: `O(1)` (encontrado en el primer `medio`)
  - Caso promedio: `O(log n)`
  - Peor caso: `O(log n)`
  - Complejidad espacial: `O(1)`

### 5. Verificar la salida real de consola
- Compila y ejecuta el proyecto usando los comandos definidos en `README.md` (o, si no se especifican, `javac -encoding UTF-8 -d bin src/*.java` y `java -cp bin AppEvaluacionEdaU3`).
- Captura la salida exacta de la terminal.
- **No inventes resultados.** Documenta literalmente la salida real obtenida.

### 6. Generar `explicacion_resolucion_todos.html`
Crea el archivo `explicacion_resolucion_todos.html` en la **raíz del proyecto** cumpliendo con estos requisitos de calidad:
- **HTML autónomo:** CSS incorporado en `<style>`, sin dependencias externas ni CDNs.
- **Diseño moderno, limpio y académico:** jerarquía tipográfica clara, paleta sobria, buen contraste y legibilidad.
- **Responsivo:** adaptable correctamente a pantallas de escritorio y móviles (tablas con desplazamiento horizontal si es necesario).
- **Estructura obligatoria:**
  1. Encabezado con título de la evaluación, asignatura (`Estructuras de Datos y Algoritmos - CDS-0202`) y contexto del proyecto.
  2. Sección independiente para **TODO 1** (explicación, pasos, código relevante y tabla de traza con los 7 registros reales).
  3. Sección independiente para **TODO 2** (explicación, variables `inicio`/`fin`/`medio`, código relevante, tabla de traza de código existente y tabla de traza de código inexistente).
  4. Sección de **Análisis de complejidad temporal y espacial**.
  5. Bloque dedicado con la **salida real de consola**.
  6. **Conclusiones finales** sobre el desempeño y la integración de ambos algoritmos.

## Restricciones
- No modificar `src/OrganizadorCatalogo.java`, `src/AppEvaluacionEdaU3.java` ni `src/LoteProducto.java`.
- No modificar ni eliminar los comentarios `TODO` existentes.
- No inventar datos ni resultados de ejecución.
- No realizar commits ni operaciones en Git salvo que el usuario lo solicite explícitamente.
