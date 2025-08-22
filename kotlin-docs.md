# Introducción a Kotlin para Desarrolladores

Este documento proporciona una introducción concisa al lenguaje de programación Kotlin. Está diseñado para desarrolladores de software familiarizados con lenguajes como Java, C#, JavaScript o Python. El objetivo es equiparlo con el conocimiento fundamental requerido para implementar el ejercicio de programación proporcionado.

## 1. Conceptos Fundamentales

Kotlin es un lenguaje de programación moderno y de tipado estático que se ejecuta en la Máquina Virtual de Java (JVM). Está diseñado para ser pragmático, conciso y seguro.

-   **Concisión:** Kotlin reduce el código repetitivo (boilerplate), permitiéndote expresar ideas con menos líneas.
-   **Seguridad contra Nulos (Null Safety):** El sistema de tipos distingue entre referencias que pueden ser nulas y las que no, eliminando en tiempo de compilación los errores de tipo `NullPointerException`.
-   **Interoperabilidad:** Es 100% interoperable con Java, lo que significa que puedes usar bibliotecas de Java sin problemas.

## 2. Sintaxis Básica

### Variables
Las variables se declaran usando `val` (inmutable, solo lectura) o `var` (mutable). La inferencia de tipos está soportada, pero también puedes declarar los tipos explícitamente.

```kotlin
// Variable inmutable (solo lectura, similar a 'final' o 'const')
val PI: Double = 3.14159
val mensaje = "Hola, Mundo!" // El tipo String es inferido

// Variable mutable
var contador = 0
contador = 10 // OK

// mensaje = "Nuevo" // Error: a un 'val' no se le puede reasignar un valor
```

### Funciones
Las funciones se declaran con la palabra clave `fun`. Los parámetros se definen como `nombre: Tipo`, y el tipo de retorno se especifica después de la lista de parámetros.

```kotlin
// Una función que toma dos enteros y devuelve su suma
fun sumar(a: Int, b: Int): Int {
    return a + b
}

// Una función sin valor de retorno (devuelve Unit, que es como 'void')
fun registrarMensaje(mensaje: String) {
    println(mensaje)
}

// Las funciones pueden simplificarse si son una única expresión
fun multiplicar(a: Int, b: Int) = a * b
```

## 3. Flujo de Control

Las estructuras de control de flujo son similares a las de otros lenguajes, con algunas mejoras.

### Expresiones Condicionales
`if-else` puede ser usado como una expresión que devuelve un valor.

```kotlin
val a = 10
val b = 20

// Uso tradicional
if (a > b) {
    println("a es mayor")
} else {
    println("b es mayor o igual")
}

// Como una expresión
val maximo = if (a > b) a else b
println("El máximo es $maximo") // Las plantillas de string usan '$'
```

### Bucles
Los bucles `for` y `while` están disponibles. El bucle `for` es particularmente potente para iterar sobre rangos y colecciones.

```kotlin
// Iterar sobre un rango
for (i in 1..5) { // Incluye el 5
    println(i)
}

// Iterar sobre una lista
val items = listOf("manzana", "banana", "cereza")
for (item in items) {
    println(item)
}

// Un bucle while estándar
var i = 5
while (i > 0) {
    println(i)
    i--
}
```

## 4. Pattern Matching con `when`

La construcción `when` es la versión mejorada de `switch` en otros lenguajes. Es extremadamente flexible y puede usarse como una declaración o como una expresión que devuelve un valor.

```kotlin
val codigo = 200

// 'when' como una expresión
val significado = when (codigo) {
    200 -> "OK"
    404 -> "No Encontrado"
    500 -> "Error Interno del Servidor"
    else -> "Código Desconocido" // La rama 'else' es obligatoria si se usa como expresión
}
println("Significado: $significado")

// 'when' para comprobar tipos o rangos
fun describir(obj: Any): String {
    return when (obj) {
        1 -> "Uno"
        "Hola" -> "Un saludo"
        is Long -> "Un número largo"
        !is String -> "No es un string"
        else -> "Desconocido"
    }
}
```

## 5. Seguridad contra Nulos (Null Safety)

Esta es una característica central de Kotlin. Por defecto, los tipos no pueden contener `null`. Para permitir que una variable almacene `null`, debes marcar explícitamente su tipo con un `?`.

```kotlin
var nombre: String = "Alice"
// nombre = null // Error de compilación

var direccion: String? = "123 Calle Principal"
direccion = null // OK

// Para acceder a propiedades de un tipo nulable de forma segura, usa el operador de llamada segura '?.'
// Devuelve null si el objeto es null, en lugar de lanzar una excepción.
val longitud = direccion?.length // 'longitud' es de tipo Int?

// El operador Elvis '?:' proporciona un valor por defecto si una expresión es nula.
val longitudSegura = direccion?.length ?: 0 // Devuelve la longitud, o 0 si 'direccion' es null
```

## 6. Data Classes

Las "data classes" son una forma concisa de crear clases cuyo propósito principal es contener datos. El compilador genera automáticamente métodos útiles como `equals()`, `hashCode()`, `toString()` y `copy()`.

```kotlin
data class Usuario(val id: Int, val nombre: String, var email: String)

val usuario1 = Usuario(1, "Alice", "alice@example.com")
println(usuario1) // Imprime un string legible: Usuario(id=1, nombre=Alice, email=alice@example.com)

// El método copy() es útil para crear una nueva instancia con algunas propiedades cambiadas.
val usuario2 = usuario1.copy(id = 2, nombre = "Bob")
```

## 7. Colecciones

Kotlin tiene una rica biblioteca estándar para trabajar con colecciones. Una distinción clave es entre colecciones de solo lectura y colecciones mutables.

### Listas
-   `List`: Una colección ordenada y de solo lectura.
-   `MutableList`: Una lista que permite añadir y eliminar elementos.

```kotlin
// Lista de solo lectura
val numeros: List<Int> = listOf(1, 2, 3)
println(numeros[0]) // Acceso por índice

// Lista mutable
val numerosMutables: MutableList<Int> = mutableListOf(1, 2, 3)
numerosMutables.add(4) // Añadir un elemento
numerosMutables.removeAt(0) // Eliminar por índice
```

### Mapas
-   `Map`: Una colección de solo lectura de pares clave-valor.
-   `MutableMap`: Un mapa que permite añadir y eliminar entradas.

```kotlin
val edadesUsuarios = mutableMapOf("Alice" to 30, "Bob" to 25)
edadesUsuarios["Charlie"] = 35 // Añadir o actualizar una entrada
println(edadesUsuarios["Alice"]) // Acceso por clave
```

### Colas (`ArrayDeque`)
Para un comportamiento de tipo cola (First-In, First-Out), `ArrayDeque` es la implementación moderna recomendada.

```kotlin
// ArrayDeque puede actuar como una cola
val colaDeTareas = ArrayDeque<String>()

colaDeTareas.add("Tarea 1") // Añadir al final
colaDeTareas.add("Tarea 2")

val proximaTarea = colaDeTareas.removeFirst() // Eliminar del frente
println(proximaTarea) // "Tarea 1"

val estaVacia = colaDeTareas.isEmpty() // Comprobar si la cola está vacía
```

## 8. Funciones Útiles de la Biblioteca Estándar

La biblioteca estándar de Kotlin proporciona potentes funciones de extensión para colecciones, que son esenciales para escribir código limpio y efectivo.

```kotlin
val numeros = listOf(1, -2, 3, -4, 5)

// .filter { predicado } -> Devuelve una nueva lista con los elementos que cumplen el predicado.
val numerosPositivos = numeros.filter { it > 0 } // [1, 3, 5]

// .map { transformacion } -> Devuelve una nueva lista con cada elemento transformado.
val numerosAlCuadrado = numeros.map { it * it } // [1, 4, 9, 16, 25]

// .forEach { accion } -> Realiza una acción para cada elemento.
numeros.forEach { println(it) }

// .sum() -> Devuelve la suma de todos los elementos.
val total = numeros.sum() // 3

// .minByOrNull { selector } -> Devuelve el elemento con el valor mínimo del selector.
data class Producto(val nombre: String, val precio: Double)
val productos = listOf(Producto("A", 10.0), Producto("B", 5.0))
val masBarato = productos.minByOrNull { it.precio } // Producto(nombre=B, precio=5.0)
```

## 9. Precondiciones

La función `require()` es una forma estándar de asegurar una precondición. Si la condición es falsa, lanza una `IllegalArgumentException`.

```kotlin
fun establecerEdad(edad: Int) {
    require(edad > 0) { "La edad debe ser positiva" }
    // ... lógica de la función
}
```

Esta guía cubre las características esenciales de Kotlin que necesitará. Buena suerte con el ejercicio.