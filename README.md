# Mejor Inversión con Backtracking

Proyecto Java que utiliza una estrategia de backtracking para seleccionar la mejor combinación de inversiones dentro de un presupuesto dado.

## Descripción

Este proyecto resuelve un problema de inversión mediante búsqueda recursiva. A partir de una lista de inversiones con monto mínimo, rentabilidad y riesgo, el programa evalúa todas las combinaciones válidas y selecciona las que maximizan la rentabilidad total.

## Estructura del proyecto

- `src/Main.java` - clase principal que crea el conjunto de inversiones, configura el presupuesto y ejecuta el algoritmo.
- `src/EncontrarInversionesImplementacion.java` - implementación del algoritmo backtracking para explorar combinaciones de inversión.
- `src/Herramientas.java` - utilería para ordenar inversiones por monto mínimo.
- `src/Resultado.java` - contenedor de las soluciones encontradas y la rentabilidad máxima.

## Funcionamiento

1. Se define un presupuesto total a invertir.
2. Se carga una lista de posibles inversiones con:
   - nombre
   - monto mínimo para invertir
   - porcentaje de rentabilidad
   - riesgo
3. El programa ordena las inversiones por monto mínimo.
4. El algoritmo recursivo prueba dos opciones para cada inversión:
   - no invertir
   - invertir con montos crecientes desde el mínimo hasta el presupuesto disponible, en pasos definidos por el incremento.
5. Cada combinación válida se evalúa y se guarda si su rentabilidad es igual o superior a la mejor conocida.
6. Finalmente se calcula el riesgo promedio de cada solución y se imprime el resultado.

## Cómo ejecutar

1. Compilar el proyecto desde la carpeta raíz del proyecto:

   ```bash
   javac -d bin src/*.java
   ```

2. Ejecutar la clase principal:

   ```bash
   java -cp bin Main
   ```

## Ejemplo de configuración

En `Main.java` se definen tres inversiones de ejemplo:

- A: monto mínimo 180, rentabilidad 21%, riesgo 11
- B: monto mínimo 94, rentabilidad 20%, riesgo 12
- C: monto mínimo 5, rentabilidad 12%, riesgo 8

Presupuesto total: `3000`
Incremento usado para explorar montos: `50`

## Notas

- El algoritmo está diseñado para generar y evaluar todas las combinaciones posibles dentro del presupuesto.
- El uso de incrementos permite ajustar la granularidad de las cantidades invertidas.
- Si se desea, se puede ampliar el proyecto para leer datos desde un archivo o desde entrada estándar.

## Mejoras posibles

- agregar lectura dinámica de inversiones desde CSV o JSON
- soportar diferentes criterios de optimización (riesgo, rentabilidad por unidad invertida, etc.)
- mejorar la eficiencia con poda adicional o programación dinámica
