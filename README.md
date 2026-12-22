# Inventory Management System

4th team: Sanzhar, Duman, Alikhan, Kaussar

Practical Work 3, Variant 04: Encapsulation and Data Validation.

A Java console application that manages inventory items. Each item has an
automatically generated ID, a name, a stock quantity and a maximum stock capacity.
All fields are private, and invalid changes are rejected without altering the item.

## Supported operations

| Option | Operation |
| --- | --- |
| 1 | Display all objects |
| 2 | Restock an item |
| 3 | Sell an item |
| 4 | Check `stockQuantity` |
| 5 | Change `maxStockCapacity` |
| 0 | Exit |

## Validation rules

- The name must not be null or blank.
- `maxStockCapacity` must be positive and not lower than the current stock.
- `stockQuantity` must stay between 0 and `maxStockCapacity`.
- Restock and sell amounts must be positive.

## How to run

A Java Development Kit (JDK) is required. From the project folder:

```bash
javac -d out src/*.java
java -cp out Main
```

In IntelliJ IDEA, open the project folder and run `Main.java`.
