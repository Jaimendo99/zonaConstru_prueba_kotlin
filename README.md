# Prueba técnica **ZonaConstru S.A.**: Algoritmo Round Robin

Bienvenido al ejercicio de programación. El objetivo de esta prueba es implementar el algoritmo de planificación de procesos **Round Robin** en Kotlin. Deberás completar la lógica de una función para que pase una serie de pruebas unitarias que validan su correcto funcionamiento.

## Descripción del Problema

El algoritmo Round Robin es un método de planificación de procesos utilizado en sistemas operativos. Asigna a cada proceso una pequeña porción de tiempo de CPU, llamada *quantum*. Cuando el quantum de un proceso expira, este es pausado y movido al final de la cola de procesos listos, y el planificador selecciona el siguiente proceso en la cola.

Para una explicación teórica detallada del algoritmo, sus características y cómo se calculan sus métricas (tiempo de retorno, tiempo de espera, etc.), por favor consulta el documento **`Planificación_Round-robin.pdf`** incluido en este repositorio.

## Prerrequisitos

Para completar este ejercicio, necesitarás tener instalado lo siguiente en tu sistema:
*   Java Development Kit (JDK) versión 11 o superior.
*   Git para clonar el repositorio.
*   (Opcional pero recomendado) Un IDE como [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/) o [Visual Studio Code](https://code.visualstudio.com/) con las extensiones de Kotlin y Gradle.

## Instrucciones

Sigue estos pasos para configurar el proyecto y comenzar a trabajar.

### 1. Clonar el Repositorio
Abre una terminal y clona este repositorio en tu máquina local usando el siguiente comando:
```bash
git clone https://github.com/Jaimendo99/zonaConstru_prueba_kotlin
cd zonaConstru_prueba_kotlin
```

### 2. Abrir el Proyecto
Este es un proyecto Gradle. Abre el directorio clonado en tu IDE de preferencia. El IDE debería detectar automáticamente que es un proyecto Gradle y configurarlo, descargando las dependencias necesarias.

### 3. Estructura del Proyecto
Los archivos más importantes para este ejercicio son:
*   `src/main/kotlin/com/zonaconstru/RoundRobin.kt`: Aquí se encuentra la función `RoundRobin` que debes implementar. **Busca el comentario `TODO(...)`**.
*   `src/test/kotlin/com/zonaconstru/RoundRobinTest.kt`: Contiene la suite de pruebas unitarias que tu implementación debe pasar. No necesitas modificar este archivo.
*   `kotlin-docs.md`: Una guía de referencia rápida de Kotlin para desarrolladores con experiencia en otros lenguajes.
*   `Planificación_Round-robin.pdf`: Documento con la explicación teórica del algoritmo.

### 4. Implementar la Solución
Tu tarea es completar la lógica dentro de la función `RoundRobin` en el archivo `RoundRobin.kt`. La función recibe un objeto `RoundRobinInput` y debe devolver un `RoundRobinOutput` con los resultados de la simulación.

## Cómo Ejecutar el Proyecto

Puedes ejecutar el programa principal para ver una salida de ejemplo o ejecutar las pruebas para validar tu solución.

### Ejecutar el Programa Principal
El archivo `Main.kt` contiene una función `main` que ejecuta el algoritmo con una lista de procesos de ejemplo e imprime el resultado en la consola.

**Desde la terminal:**
```bash
# En macOS/Linux
./gradlew run

# En Windows
gradlew.bat run
```

**Desde el IDE:**
Busca la función `main` en el archivo `src/main/kotlin/com/zonaconstru/Main.kt` y haz clic en el icono de "play" (▶️) que aparece junto a ella.

### Ejecutar las Pruebas
Hemos proporcionado una suite de pruebas unitarias para validar tu implementación contra varios casos, incluyendo casos borde.

**Desde la terminal:**
```bash
# En macOS/Linux
./gradlew test

# En Windows
gradlew.bat test
```
Una ejecución exitosa mostrará un mensaje como `BUILD SUCCESSFUL`. Si alguna prueba falla, Gradle proporcionará un informe detallado indicando qué prueba falló y por qué.

**Desde el IDE:**
Puedes hacer clic derecho sobre el archivo `RoundRobinTest.kt` y seleccionar "Run 'RoundRobinTest'". También puedes ejecutar pruebas individuales haciendo clic en el icono de "play" junto a cada función de prueba.

## Objetivo Final
El objetivo es implementar el algoritmo de tal manera que **todas las pruebas** en `RoundRobinTest.kt` se ejecuten exitosamente.