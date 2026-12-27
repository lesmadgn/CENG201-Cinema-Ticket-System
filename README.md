# CENG201-Cinema-Ticket-System

A **Cinema Ticket and Seat Management System** developed in Java for the **CENG 201 – Data Structures and Algorithms** course. All core data structures (**Singly Linked List**, **Queue**, and **Stack**) and the **Merge Sort** algorithm are implemented from scratch without using Java's built-in collection classes (`ArrayList`, `LinkedList`, `Queue`, `Stack`, etc.).

---

## Project Overview

The project is organized into four main tasks and an interactive bonus module:

* **Task 1 – Ticket Reservation List (`Ticket`, `TicketList`):** Custom Singly Linked List for managing active ticket reservations (insert, delete by ID, search by ID, print, and array conversion for sorting).
* **Task 2 – Seat Waiting Queue (`SeatRequest`, `SeatQueue`):** Custom FIFO (First-In, First-Out) Queue implemented with linked nodes to process waiting seat requests fairly in arrival order.
* **Task 3 – Cancelled Ticket Stack (`CancellationRecord`, `CancellationStack`):** Custom LIFO (Last-In, First-Out) Stack for tracking recent ticket cancellations and supporting undo-style inspection (`push`, `pop`, `peek`).
* **Task 4 – Integrated Cinema Management System (`CinemaSystem`):** Combines all three structures into a unified system:
  * Cancelling a ticket pushes a record to `CancellationStack` and automatically removes it from `TicketList`.
  * Processing a waiting customer dequeues from `SeatQueue` and generates a new active `Ticket` in `TicketList`.
  * Sorts active tickets chronologically by `showTime` (`HH:mm`) using a custom stable **Merge Sort** implementation.
* **Bonus / Creativity Features (`Main`, `CinemaSystem`):**
  * **Interactive CLI Menu:** Launches optionally after the automated Task 1–4 test suites complete, with `try-catch` input validation.
  * **Movie Filter (`searchTicketsByMovie`):** Case-insensitive search across active reservations by movie title.
  * **Live Statistics Dashboard (`printStatistics`):** Displays active ticket count, waiting queue length, total cancellations, and the most recent cancellation (`peek`) in one summary view.

---

## Project Structure

```text
CENG201-Cinema-Ticket-System/
├── README.md
└── src/
    ├── Ticket.java              # Model class for active cinema tickets
    ├── TicketList.java          # Custom Singly Linked List (Task 1)
    ├── SeatRequest.java         # Model class for waiting queue requests
    ├── SeatQueue.java           # Custom FIFO Queue (Task 2)
    ├── CancellationRecord.java  # Model class for cancelled tickets
    ├── CancellationStack.java   # Custom LIFO Stack (Task 3)
    ├── CinemaSystem.java        # Integrated system, Merge Sort & bonus tools (Task 4)
    └── Main.java                # Automated Task 1–4 tests & Interactive CLI Menu
```

---

## Time & Space Complexity Summary

| Component | Operation | Time Complexity | Space Complexity |
| :--- | :--- | :---: | :---: |
| **TicketList** (Linked List) | `addTicket` (tail) | `O(1)` / `O(n)` | `O(1)` |
| **TicketList** (Linked List) | `removeTicket` / `searchTicket` / `printList` | `O(n)` | `O(1)` |
| **SeatQueue** (FIFO Queue) | `enqueue` / `dequeue` / `peek` | `O(1)` | `O(1)` |
| **CancellationStack** (LIFO Stack) | `push` / `pop` / `peek` | `O(1)` | `O(1)` |
| **CinemaSystem** (Merge Sort) | `sortAndPrintTicketsByShowTime` | `O(n log n)` | `O(n)` |

---

## How to Run

### Option 1: Terminal / Command Line
```bash
cd src
javac *.java
java Main
```

### Option 2: IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA.
2. Open `src/Main.java` and click **Run (`Main.main()`)**.
3. The console will execute **Tasks 1–4** automatically and then prompt whether to launch the **Interactive Cinema Management Menu** (`E/H`).

---

## Author

* **Name:** Esma Gül Doğan
* **Student ID:** [Öğrenci Numaran]
* **Course:** CENG 201 – Data Structures and Algorithms
* **GitHub:** [@lesmadgn](https://github.com/lesmadgn)
