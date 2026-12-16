# FoodSaver — Smart Food Price Comparison and Meal Value Finder

A Java 25 console application using JDBC and MySQL. It lets a user browse restaurants, search and compare food prices, create a multi-item meal basket, compare whole-basket totals (including delivery), and find the lowest price per serving.

## Prerequisites

- JDK 25 or later
- Maven 3.9 or later
- MySQL Server 8+ running locally
- VS Code with **Extension Pack for Java** (recommended)

## Setup

1. In MySQL Workbench or a MySQL terminal, run `database/foodsaver.sql`. It creates the `foodsaver` database and demo records.
2. Copy `config.properties.example` to `config.properties` in the project root.
3. Edit only `db.user` and `db.password` (and `db.url` if MySQL is not on port 3306). `config.properties` is ignored by Git so your password is not committed.
4. Open this folder in VS Code. When prompted, trust the project / import the Maven project.
5. In the VS Code terminal, run:

   ```powershell
   mvn clean compile
   mvn exec:java
   ```

## Example result

```text
=== FOODSAVER: Smart Food Price Comparison ===
1. View restaurants
2. Search food / compare prices
3. Add item to meal basket
4. Compare meal basket
5. Best value for money
6. View basket
0. Exit

Choose: 5
Food name: Burger
Bite Corner     Rs. 100.00 for 1 serving(s) | Rs. 100.00 per serving
Urban Plate     Rs. 150.00 for 2 serving(s) | Rs. 75.00 per serving
Spice Route     Rs. 120.00 for 1 serving(s) | Rs. 120.00 per serving
Best value: Urban Plate — Rs. 75.00 per serving.
```

## Design notes

- All SQL input uses `PreparedStatement`.
- Basket comparison considers only restaurants that offer every selected item and includes that restaurant's delivery fee.
- The schema stores `serving_size`, so value is computed fairly as `price / serving size`.
