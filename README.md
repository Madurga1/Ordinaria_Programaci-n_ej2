# Gestión de vehículos en Java (POO)

Programa de consola en Java que modela un catálogo de coches con **herencia, clases abstractas y polimorfismo**. Cada tipo de coche aplica su propia reprogramación de motor y el programa muestra el catálogo con la potencia ya actualizada.

> Ejercicio del módulo de Programación (1.º DAW, Universidad Europea).

## Qué demuestra

- **Clase abstracta** `Coche` con los atributos comunes (marca, modelo, matrícula, CV, cilindrada, precio) y un método abstracto `reprogramarMotor()`.
- **Herencia**: `Deportivo` y `TodoTerreno` extienden `Coche` y añaden sus propios atributos (par motor y tracción).
- **Polimorfismo**: se recorre una única `ArrayList<Coche>` y cada objeto ejecuta su propia versión de `reprogramarMotor()`:
  - Deportivo: +25 % de potencia
  - Todoterreno: +10 % de potencia
- **Encapsulación**: atributos privados con getters/setters y `toString()` sobrescrito en cada subclase.

## Estructura

```
src/
├── Coche.java         # Clase abstracta base
├── Deportivo.java     # Subclase: añade par motor (Nm)
├── TodoTerreno.java   # Subclase: añade tracción
└── Entrada.java       # main: crea el catálogo, reprograma y lista
```

```
          Coche (abstract)
     + reprogramarMotor()
        /             \
  Deportivo        TodoTerreno
  (+25 % CV)        (+10 % CV)
```

## Cómo ejecutarlo

Requiere Java 8 o superior (JDK).

```bash
javac -d out src/*.java
java -cp out Entrada
```

## Salida

```
Reprogramando motores..

 Lista de coches

Marca: Ferrari | Modelo: JD | Matrícula: 1234ABC | CV: 950 | CC: 3902 | Precio: 280560.0 € | Par: 840 Nm | Tipo: Deportivo
Marca: Porsche | Modelo: KLM | Matrícula: 5678DEF | CV: 637 | CC: 3996 | Precio: 175000.0 € | Par: 607 Nm | Tipo: Deportivo
Marca: Toyota | Modelo: Arus | Matrícula: 9459XYZ | CV: 332 | CC: 2755 | Precio: 65080.0 € | Tracción: 4x4 | Tipo: Todoterreno
Marca: Land Rover | Modelo: Velar | Matrícula: 4371GHI | CV: 283 | CC: 1999 | Precio: 72000.0 € | Tracción: 4x4 | Tipo: Todoterreno
```

## Posibles mejoras

- Menú interactivo para dar de alta, buscar y eliminar coches.
- Validar la matrícula con una expresión regular.
- Tests unitarios con JUnit para el cálculo de la reprogramación.
