# Curso Java - Devtalles - Explora el lenguaje desde cero

Pequeño proyecto de ejemplo en Java con varias clases y programas de demostración que ilustran conceptos básicos: entrada por consola, constantes, clases y métodos.

## Estructura del proyecto

- `src/`
  - `Main.java` - Programa principal simple que imprime un mensaje y un bucle for.
  - `constante/PracticaConstante.java` - Ejemplo que muestra el uso de constantes (`final`) y cálculo de salario neto.
  - `HouseExample/House.java` - Clase `House` con atributos y métodos (abrir puerta, calcular área).
  - `HouseExample/HouseMain.java` - Programa que crea una instancia de `House`, asigna valores y llama a sus métodos.
  - `project/GradeCalculator.java` - Programa interactivo que solicita notas por consola y calcula el promedio; permite repetir la ejecución.

## Requisitos

- JDK 17 o superior instalado (javac / java en PATH). Se recomienda usar JDK 21 (LTS) si estás actualizando a la versión más reciente compatible.
- Maven 3.9+ instalado si quieres usar Maven para construir el proyecto. (Maven 4.x también es compatible en la mayor parte de proyectos, pero verifica compatibilidades de plugins si migras).

**Nota / Suposición**: Este repositorio actualmente no contiene un `pom.xml` ni configuración de Maven; las instrucciones de Maven abajo son opcionales — puedes seguir usando `javac`/`java` o añadir un `pom.xml` para apoyar `mvn`.

## Compilar

Desde la raíz del proyecto (donde está `src/`), puedes compilar todos los archivos .java en una carpeta de salida (por ejemplo `out`):

```bash
javac -d out $(find src -name "*.java")
```

Esto crea la estructura de paquetes compilada bajo `out/`.

### Usando Maven (opcional)

Si añades un `pom.xml` al proyecto, puedes compilar con Maven (ejemplo):

```bash
mvn compile
```

Y ejecutar una clase (con el plugin `exec` o configurando un `mainClass`) por ejemplo:

```bash
mvn -q exec:java -Dexec.mainClass="Main"
```

(Recuerda ajustar el `mainClass` con el paquete completo si es necesario, por ejemplo `project.GradeCalculator`.)

## Ejecutar

Ejemplos de ejecución (después de compilar):

- Ejecutar `Main` (clase sin paquete):

```bash
java -cp out Main
```

- Ejecutar `PracticaConstante` (paquete `constante`):

```bash
java -cp out constante.PracticaConstante
```

- Ejecutar `HouseMain` (paquete `HouseExample`):

```bash
java -cp out HouseExample.HouseMain
```

- Ejecutar `GradeCalculator` (paquete `project`) — este programa usa entrada por consola:

```bash
java -cp out project.GradeCalculator
```

Nota: si tu shell no soporta la expansión con `$(find ...)` puedes compilar con `javac -d out src/**/*.java` dependiendo de tu entorno.

## Resumen rápido de los archivos

- `Main.java`:
  - Imprime un mensaje de bienvenida y muestra los valores de `i` en un bucle `for` de 1 a 5.

- `constante/PracticaConstante.java`:
  - Define constantes `TAX_RATE` y `ANNUAL_INTEREST_RATE`, calcula un `netSalary` simple a partir de un `grossSalary` fijo y lo imprime.

- `HouseExample/House.java`:
  - Clase con campos `doors`, `windows`, `size`, método `openDoor()` que imprime un mensaje y `calculateArea()` que devuelve `size * size`.

- `HouseExample/HouseMain.java`:
  - Crea un objeto `House`, asigna valores a sus campos, llama `openDoor()` y muestra el área calculada.

- `project/GradeCalculator.java`:
  - Programa interactivo que pide la edad (no usada en el cálculo) y tres notas, calcula el promedio y muestra si aprobó (promedio >= 6). Pregunta si desea repetir.

## Buenas prácticas y próximos pasos

- Añadir un `build` simple usando Gradle o Maven si el proyecto crece.
- Añadir pruebas unitarias (JUnit) para métodos como `calculateArea()`.
- Manejar robustamente la entrada por consola en `GradeCalculator` (validación de enteros, evitar excepciones si la entrada es inválida).

---


## Imagenes informativas 

Acceso
![acceso.png](img/acceso.png)

Atributo
![atributo_estatico.png](img/atributo_estatico.png)

##  Ejemplo de las clases

> Esta es la url donde puedo contrar informacion del [Wraper](https://github.com/DevTalles-corp/java-wrapper-methods)
> Ejemplo de las clases String [aqui](https://github.com/DevTalles-corp/java-string-methods)

`Generated on 2026-01-16`
