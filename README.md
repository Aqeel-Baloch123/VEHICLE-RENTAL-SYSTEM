# Vehicle Rental Management System

A Java Swing desktop application for a small vehicle rental shop. The admin can manage the fleet and the customers, rent vehicles out, take them back, and charge a fine for late returns.

Made by **Muhammad Aqeel** as the Semester 3 project for Object-Oriented Programming (Java).

---

## Features

| Module | What it does |
| --- | --- |
| Login | Admin logs in with a username and password. A wrong or empty login shows an error. |
| Dashboard | Shows total, available and rented vehicles, registered customers, active rentals and total revenue. The numbers update as soon as something changes. |
| Vehicle Management | Add, update, delete and search cars, bikes and trucks. Each type has its own extra field (seats, engine CC, load in kg). The list can be sorted by ID, brand or rent per day. |
| Customer Management | Register, update, delete and search customers (name, phone, CNIC, license number). Shows how many rentals each customer has completed. |
| Rent / Return | Rent an available vehicle to a customer for a number of days. On return, enter the days the vehicle was kept. A late fine is added automatically and the vehicle becomes available again. |
| Rental Records | Searchable history of all rentals (by customer name, vehicle registration number or rental ID), or only the active ones. |
| Invoice | Every return saves a receipt as a text file, for example `invoice_4.txt`. |
| Repeat-customer discount | A customer with 3 or more completed rentals gets 10% off the rent. The fine is not discounted. |
| Saved data | Vehicles, customers and rentals are saved to text files and loaded again when the app starts. |

### Business rules

| Vehicle | Rent per day | Fine per extra day |
| --- | --- | --- |
| Car | 5000 | 2000 |
| Bike | 1500 | 500 |
| Truck | 8000 + 0.1 per kg of load | 3000 |

- A vehicle that is already rented cannot be rented again.
- A vehicle or customer that appears in the rental records cannot be deleted.
- Registration numbers and customer CNICs must be unique.
- Text fields cannot contain commas, because the data files use commas to separate fields.

---

## How to run

**Requirements:** JDK 17 or newer, and IntelliJ IDEA (Community Edition is fine).

**In IntelliJ**
1. Clone this repository and open the folder in IntelliJ.
2. If the classes show errors, right-click the `src` folder and choose **Mark Directory as > Sources Root**.
3. Open `src/Main.java` and click the green Run button.

**From the command line** (in the project folder)
```
javac -d out src\*.java src\models\*.java src\services\*.java src\gui\*.java src\exceptions\*.java
java -cp out Main
```

**Default login**

| Username | Password |
| --- | --- |
| `admin` | `12345` |

The data files (`vehicles.txt`, `customers.txt`, `rentals.txt`) and the invoices are created in the project folder the first time something is saved.

---

## Project structure

```
src/
├── Main.java                      # starts the application
├── models/                        # the data classes
│   ├── Person.java
│   ├── Customer.java
│   ├── Admin.java
│   ├── Vehicle.java               # abstract
│   ├── Car.java
│   ├── Bike.java
│   ├── Truck.java
│   └── Rental.java
├── services/                      # the logic and file handling
│   ├── AdminService.java
│   ├── VehicleService.java
│   ├── CustomerService.java
│   ├── RentalService.java
│   └── FileHandler.java
├── gui/                           # the Swing screens
│   ├── BaseFrame.java
│   ├── LoginFrame.java
│   ├── DashboardFrame.java
│   ├── VehicleFrame.java
│   ├── CustomerFrame.java
│   ├── RentFrame.java
│   └── RecordsFrame.java
└── exceptions/
    ├── InvalidLoginException.java
    └── VehicleNotAvailableException.java
```

---

## Where each OOP pillar is used

### Encapsulation
- Every field in the model classes is `private` and is reached through getters and setters. The setters check the value first, for example `Person.setId()` only accepts an ID above 0 and `Car.setSeats()` only accepts more than 0 seats.
- `Rental` changes its own state through `returnVehicle(int daysKept)`, which sets the fine, marks the rental as returned and makes the vehicle available again.

### Inheritance
- `Person` is the parent of `Customer` and `Admin`. They reuse `id`, `name` and `phone` through `super(...)`.
- `Vehicle` is the parent of `Car`, `Bike` and `Truck`.
- `BaseFrame` extends `JFrame` and is the parent of every screen, so the window setup and helper methods are written once.
- `InvalidLoginException` and `VehicleNotAvailableException` extend `Exception`.

### Polymorphism
- `Person.getRoleDetails()` is overridden in `Customer` (CNIC and license) and `Admin` (username).
- `Vehicle.getDetails()` and `toString()` are overridden in `Car`, `Bike` and `Truck` to add their own field.
- `Rental` calls `vehicle.calculateRent(days)` and `vehicle.calculateFine(extraDays)` without knowing which type of vehicle it holds. The right version runs at runtime.
- `VehicleService.updateVehicle()` and the file loader use casting, for example `((Bike) v).setEngineCC(extra)`.

### Abstraction
- `Vehicle` is an abstract class. It declares the abstract methods `calculateRent(int days)`, `calculateFine(int extraDays)` and `getType()`. Each child class provides its own formula and hides the details.

---

## Other concepts used

- **Static members:** `Vehicle`, `Customer` and `Rental` each have a static `lastId` with `getNextId()` and `setLastId()` to create unique IDs.
- **Constructors:** default and parameterized constructors in every model class. `Rental` has two constructors, one for a new rental and one for loading from a file. `CustomerService.addCustomer(...)` is overloaded.
- **Association and composition:** a `Rental` holds a `Customer` and a `Vehicle`. The services keep the objects in `ArrayList`s.
- **File handling:** `FileHandler` uses `BufferedWriter`/`FileWriter` and `BufferedReader`/`FileReader` to save and load the data and to write invoices.
- **Exception handling:** `try`, `catch`, `throw` and `throws`, plus the two custom exceptions. The screens catch errors and show the message in a dialog.
- **Collections:** `ArrayList<Vehicle>`, `ArrayList<Customer>`, `ArrayList<Rental>`.
- **Sorting:** a bubble sort in `VehicleService.getSorted()`.
- **gui:** Java Swing with `ActionListener` handlers on every button.

---

## Demo workflow

1. Run the app and log in with `admin` / `12345`.
2. Open **Manage Vehicles** and add a vehicle.
3. Open **Manage Customers** and register a customer.
4. Open **Rent / Return**, rent the vehicle to the customer, and check that the available count on the dashboard goes down.
5. Return it late. The fine is calculated, an invoice file is saved, and the vehicle is available again.
6. Open **Rental Records** and search for the completed rental.
