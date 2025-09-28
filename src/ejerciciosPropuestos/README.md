# Ejercicios Propuestos - Clase 8

### Ejercicio 1: Calculadora de Edad

**Objetivo:** Crear un programa que calcule la edad de una persona basándose en su fecha de nacimiento.

**Requisitos:**
1.  Pide al usuario que ingrese su fecha de nacimiento en formato `dd/MM/yyyy`.
2.  Usa un `DateTimeFormatter` para "parsear" ese texto a un objeto `LocalDate`.
3.  Obtén la fecha actual con `LocalDate.now()`.
4.  Calcula la diferencia de años entre la fecha actual y la fecha de nacimiento. Puedes usar `Period.between(fechaNac, fechaActual).getYears();` (¡investiga la clase `Period`!).
5.  Muestra la edad del usuario.

### Ejercicio 2: Formateador de Productos

**Objetivo:** Crear un programa que muestre la información de un producto con un formato numérico y de moneda profesional.

**Requisitos:**
1.  Pide al usuario el nombre de un producto (ej: "Laptop Gamer").
2.  Pide al usuario la cantidad en inventario (ej: 1500).
3.  Pide al usuario el precio unitario (ej: 1250.75).
4.  Muestra un resumen del producto con la cantidad formateada con separadores de miles y el precio formateado como moneda de Costa Rica.

### Ejercicio 3 (Reto): Explorador de Directorios

**Objetivo:** Crear un programa que liste el contenido de un directorio especificado por el usuario.

**Requisitos:**
1.  Pide al usuario la ruta de un directorio en su computadora.
2.  Crea un objeto `File` con esa ruta.
3.  Primero, verifica si la ruta existe y si es un directorio.
4.  Si es así, usa el método `.listFiles()` para obtener un array de `File` con todo su contenido.
5.  Recorre el array y, por cada elemento, imprime su nombre y si es un `[Directorio]` o un `[Archivo]`.