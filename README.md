# Vehicle Management System

## Project Overview
A Java console program that manages different vehicles and their drivers.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` reuse the data and behavior of `Vehicle`.
- **Abstraction:** `Vehicle` is abstract and requires each subclass to define how its engine starts and stops.
- **Association:** each `Vehicle` holds a reference to a `Driver`, and one `Driver` can serve several vehicles. The assignment calls the first link composition. Strictly, it behaves as aggregation, because drivers are created outside the vehicles and continue to exist without them.

## Class Hierarchy
```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Car <|-- ElectricCar
    Vehicle o-- Driver
    class Vehicle {
        <<abstract>>
        -String brand
        #int year
        +startEngine()*
        +stopEngine()*
        +displayInfo()
    }
```
`Car`, `Motorcycle` and `Truck` are direct subclasses of `Vehicle`. `ElectricCar` is a direct subclass of `Car` and an indirect subclass of `Vehicle`.

**Overridden methods:** every subclass overrides `startEngine()` and `stopEngine()`. Each also extends `displayInfo()`, calling `super.displayInfo()` before printing its own fields.

**Access modifiers**
| Modifier | Used for | Reason |
|---|---|---|
| `private` | `brand`, `driver`, subclass and `Driver` fields | Encapsulation |
| `protected` | `year`, `getBrand()` | Available to subclasses (and the same package) |
| default | `typeName()` | Helper for classes in the same package |
| `public` | Constructors and main operations | The class interface |

## Compile and Run
From the project root:
```
javac -d out src/*.java
java -cp out Main
```

## Screenshots
![()]

## Reflection
Inheritance let me write the shared data and behavior once in `Vehicle`, so each subclass only contains what makes it different. Method overriding meant that `Main` could treat every object as a `Vehicle` while Java still ran the correct version at runtime. Adding `ElectricCar` required no changes to the loop.

The main difficulty with access levels is that `protected` is wider than it sounds: it allows access from the whole package as well as from subclasses. Since all classes here are in the same default package, `protected` and default access behave almost the same, and the difference would only appear if the classes were split into packages. For that reason most fields are `private`.