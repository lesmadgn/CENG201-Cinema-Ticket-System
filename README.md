# 🎬 CENG201 – Cinema Ticket System

A Cinema Ticket and Seat Management System implemented from scratch in Java for **CENG 201 – Data Structures and Algorithms**, without using built-in Java collection classes.

## 📋 Project Architecture

| Module | Classes | Data Structure / Algorithm | Key Operations | Time Complexity |
| :--- | :--- | :--- | :--- | :---: |
| **Task 1** | `Ticket`, `TicketList` | Singly Linked List | Add, remove, search, print tickets | `O(n)` *(search/delete)* |
| **Task 2** | `SeatRequest`, `SeatQueue` | FIFO Queue | `enqueue`, `dequeue`, `peek` | `O(1)` |
| **Task 3** | `CancellationRecord`, `CancellationStack` | LIFO Stack | `push`, `pop`, `peek` | `O(1)` |
| **Task 4** | `CinemaSystem` | Integrated + Merge Sort | Sync all structures, sort by `showTime` | `O(n log n)` |
| **Bonus** | `Main`, `CinemaSystem` | Interactive CLI | Live menu, movie search, dashboard | `O(n)` *(movie filter)* |

## ▶️ How to Run

Open the project in IntelliJ IDEA and run `src/Main.java`, or run via terminal:

```bash
cd src
javac *.java
java Main
```

> Automated tests for **Tasks 1–4** run first, followed by an optional prompt (`E/H`) to launch the **Interactive Cinema Management Menu**.

## 👤 Author

| Name | Student ID | Course |
| :--- | :---: | :--- |
| **Esma Gül Doğan** | `[Öğrenci Numaran]` | CENG 201 – Data Structures and Algorithms |
