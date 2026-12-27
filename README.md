# CENG201-Cinema-Ticket-System

A Cinema Ticket and Seat Management System implemented from scratch in Java for **CENG 201 – Data Structures and Algorithms**, without using built-in Java collection classes.

## Features

* **Ticket Reservation List (`Ticket`, `TicketList`):** Custom Singly Linked List to add, remove, search, and list active tickets.
* **Seat Waiting Queue (`SeatRequest`, `SeatQueue`):** Custom FIFO Queue to handle waiting seat requests in arrival order.
* **Cancelled Ticket Stack (`CancellationRecord`, `CancellationStack`):** Custom LIFO Stack to track and inspect recent cancellations (`push`, `pop`, `peek`).
* **Integrated System (`CinemaSystem`):** Connects all three data structures and sorts active tickets by `showTime` using **Merge Sort** ($O(n \log n)$).
* **Bonus Features (`Main`, `CinemaSystem`):** Interactive CLI menu after automated tests, movie-based ticket search, and a summary statistics dashboard.

## How to Run

Open the project in IntelliJ IDEA and run `src/Main.java`, or compile via terminal:

```bash
cd src
javac *.java
java Main
```

## Author

* **Esma Gül Doğan** (Student ID: `[Öğrenci Numaran]`)
* CENG 201 – Data Structures and Algorithms
