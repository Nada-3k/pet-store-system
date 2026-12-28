# Pet Store System

A Java pet shop simulator with a console menu and a small JavaFX window. Customers browse pets and accessories, place an order, and get a total that includes 15% VAT.

## Features

- Browse pets (cats, dogs) and accessories (food, toys)
- Place, view and cancel an order
- Automatic pricing, including extras for trained dogs, playful cats and safe toys
- Save the order to `Order.txt` and read it back
- Display the catalogue in a JavaFX window
- Exception handling for invalid menu input

## Concepts used

Inheritance, abstract classes, interfaces, polymorphism, composition, `ArrayList`, file I/O, exception handling and JavaFX.

```
Item (abstract)
├── Pet (abstract)
│   ├── Cat
│   └── Dog
└── Accessory (abstract)
    ├── Food
    └── Toy
```

`Item` and `Order` implement `Calculation`, and `Order` also implements `Printable`.

## Run it

You need a JDK that includes JavaFX, such as Azul Zulu FX.

```bash
javac -d out src/petstore/*.java
java -cp out petstore.PetStoreApp
```

Item IDs to try in an order: `112`, `121`, `221`, `231`.

## About

Group project (four students) for CS 111, Programming Language 2, Princess Nourah bint Abdulrahman University, 2025.
