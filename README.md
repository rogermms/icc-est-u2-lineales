# Estructuras de datos lineales

**Proyecto:** `icc-est-u2-lineales`  
**Integrante:** Roger Macas

## Descripción

Proyecto de implementación de estructuras de datos lineales en Java.
Organiza ejemplos, demostraciones guiadas y ejercicios prácticos de
pilas (stacks) 

## Organización del proyecto

```text
src/
├── App.java
├── models/
│   └── Person.java
├── stacks/
│   ├── StacksEjemplos.java
│   ├── demos/
│   │   ├── StacksDemos.java
│   │   ├── StackDemo1.java
│   │   └── StackDemo2.java
|   |   └── StackDemo3.java
│   └── exercises/
│       ├── StacksEjercicios.java
│       ├── StackEjercicio1.java
│       └── StackEjercicio2.java
│       └── StackEjercicio3.java
│       └── StackEjercicio5.java
│       └── StackEjercicio6.java
│       └── StackEjercicio7.java
│       └── StackEjercicio9.java
|       
└── .gitignore
```
## Demostraciones guiadas
Implementacion de `src/stacks/demos/` coordinado por StackDemos e invocacion por medio de la App:
**StackDemo1.java:** Validacion de Limitadores.
**StackDemo2.java:** Inversion del orden de las palabras.
**Stackdemo3.java:** Evaluacion de expresiones posfijas.
**StackDemos.java:** Clase que coordina y ejecuta `run()` de cada demostracion desde un constructor.

## Ejercicios Prácticos

Implementaciones en src/stacks/exercises/ coordinadas por StacksEjercicios e invocadas desde App: 

- ***StackEjercicio1.java**: Registro de números.
- **StackEjercicio2.java**: Inversión de caracteres.
- **StackEjercicio3.java**: Extracción de los últimos k elementos.
- **StackEjercicio5.java**: Conversión decimal a binario.
- ***StackEjercicio6.java**: Copia independiente de una pila.
- **StackEjercicio7.java**: Eliminación de un valor.
- **StackEjercicio9.java**: Pila con consulta del mínimo.
- **StacksEjercicios.java**: Clase coordinadora que ejecuta run() de cada ejercicio desde su constructor.

## Componentes

| Componente | Responsabilidad |
|---|---|
| `App.java` | Punto de entrada del proyecto. |
| `models/` | Modelos de datos compartidos. |
| `stacks/` | Implementaciones y aplicaciones de pilas. |
| `demos/` | Demostraciones guiadas del material teórico. |
| `exercises/` | Soluciones de ejercicios prácticos. |
| `*Ejemplos.java` | Ejemplos desarrollados en clase. |
| `*Demos.java` | Coordinación de las demostraciones. |
| `*Ejercicios.java` | Coordinación de los ejercicios. |

## Ejecución

`App.java` constituye el único punto de entrada del proyecto.

Las clases coordinadoras ejecutan los ejemplos, demostraciones
y ejercicios correspondientes a cada estructura de datos.

Cada demostración y ejercicio se implementa en un archivo
independiente, sin definir métodos `main` adicionales.

## Modelos compartidos

El paquete `models` contiene las clases reutilizables por las
diferentes estructuras de datos.

```java
public record Person(int id, String name, int age) {}
```

![Diagramas UML Person](<assets/Diagrama UML Person.png>)

## Material de referencia

- [Pilas en Java](https://pablot18.github.io/icc-mat-estructura_datos/03-data-structures/3.1.1-stacks/java/index.html)

**Repositorio Personal:** https://github.com/rogermms/icc-est-u2-lineales.git