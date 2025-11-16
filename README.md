# Sistema de Registro y Análisis de Ventas (Java)

# tarea 2 de POO

## Aurtores

### Andres Mauricio Quintero Rios

### Jhojanth Camilo Alegria Escobar

  
## Objetivo

Implementar un programa en Java que permita registrar las ventas de varios productos durante el día y aplicar estructuras de datos y control (variables, condicionales, ciclos) para calcular totales y generar un resumen diario.

## Requisitos funcionales

- Solicitar repetidamente al usuario:
  - Nombre del producto (String)
  - Precio unitario (double)
  - Cantidad vendida (int)
- Calcular total por producto: precio * cantidad.
- Permitir registrar tantos productos como el usuario desee; el usuario podrá terminar indicando 'n', 'no' o 'salir' cuando se le pregunte si desea continuar.
- Al finalizar mostrar:
  - Total general del día.
  - Cantidad de productos con ventas altas (>= $100.000).
  - Cantidad de productos con ventas bajas (< $50.000).
  - Mensaje según total del día:
    - >= $500.000 → "¡Buen día de ventas!"
    - 200.000–499.999 → "Día regular."
    - < 200.000 → "Pocas ventas hoy."

## Archivo de referencia

El programa principal se encuentra en `src/App.java`.

## Compilar y ejecutar (Windows - cmd.exe)

```bat
javac -d bin src\App.java
java -cp bin App
```

## Ejemplo de ejecución (flujo)

1. El programa solicita el nombre del producto.
2. Solicita el precio unitario.
3. Solicita la cantidad vendida.
4. Muestra el total de esa venta.
5. Pregunta si desea registrar otro producto (da 'enter' para continuar o 'n'/'no'/'salir' para terminar).
6. Al finalizar muestra el resumen del día.

Ejemplo rápido (usuario → programa):

- Nombre: Camisa
- Precio: 25000
- Cantidad: 3
- Total producto: 75000
- Continuar? s

- Nombre: Pantalón
- Precio: 60000
- Cantidad: 2
- Total producto: 120000
- Continuar? n

Resumen final:
- Total general: 195000
- Ventas altas (>=100000): 1
- Ventas bajas (<50000): 0
- Mensaje: Día regular.

## Mejoras sugeridas

- Internacionalizar el formato de moneda (Locale) para mostrar separadores y moneda correctamente.


