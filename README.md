# 🛒 Grocery Checkout Line — Custom Singly Linked List in Java

This project is a **fun, real-life simulation of a grocery store checkout line** implemented using a **custom Singly Linked List** in Java (not `java.util.LinkedList`).  

It started as a learning exercise to deeply understand how **linked lists work** by building:
- A **core linked list implementation (`SinglyLinkedList<T>`)**
- A **console-based To-Do manager**
- A **graphical UI** using Java Swing that visualizes the checkout line with **nodes and arrows**

---

## 🚀 Features

### 🔧 Linked List Implementation
- Insert at head (**O(1)**)
- Insert at tail (**O(1)** with tail pointer)
- Insert at position (**O(n)**)
- Remove at head (**O(1)**)
- Remove at tail (**O(n)**)
- Remove at position (**O(n)**)
- Remove by predicate (first match) (**O(n)**)
- Search / contains / indexOf (**O(n)**)
- Reverse list (**O(n)** in-place)
- Convert to `ArrayList<T>` for easy iteration

### 📝 Console App (To-Do List Manager)
- Add a task
- Remove task by index or title
- Mark tasks as done
- Reverse the task order
- Print the task list

### 🖥️ Swing UI (Grocery Checkout Simulation)
- Each **customer is a node** (`Customer {id, name, items}`)
- **Visual cards + arrows** to represent linked nodes
- Add customer to end (enqueue, O(1))
- Add VIP to front (O(1))
- Serve next customer (dequeue, O(1))
- Remove by name (O(n))
- Reverse the checkout line (O(n))
- Live stats: size, head, tail, estimated wait time
- Event log of operations
- Learning legend shows **Big-O complexity** of each operation

---

## 📂 Project Structure

linkedlist-grocery-ui/
│
├── SinglyLinkedList.java # Core data structure (generic, reusable)
├── Task.java # Model for console To-Do list
├── Main.java # Console To-Do menu app
├── TodoUI.java # Basic Swing UI for To-Do list
├── Customer.java # Model for grocery checkout simulation
├── GroceryLineUI.java # Fun Swing UI visualizing the checkout line
├── .gitignore # Ignore compiled files
└── README.md # Project documentation



---

## ⚡ How to Run

### 1️⃣ Requirements
- [JDK 17+](https://adoptium.net/temurin/releases/)
- [VS Code](https://code.visualstudio.com/) with Java extensions **or** any Java IDE
- [Git](https://git-scm.com/downloads)

### 2️⃣ Clone the Repo
```bash
git clone https://github.com/<YOUR-USERNAME>/linkedlist-grocery-ui.git
cd linkedlist-grocery-ui
3️⃣ Compile
javac *.java
4️⃣ Run
Console To-Do Manager
java Main
Swing To-Do UI
java TodoUI
Grocery Checkout Simulation (Fun Visual UI)
java GroceryLineUI

🎮 Demo — Grocery UI

Add random or custom customers

Insert VIPs at the front

Serve next in line

Remove by name

Reverse the line

Each action updates the visual linked list with cards + arrows and shows complexity (O(1) vs O(n)).

📚 Learning Outcomes

Understand linked lists deeply: nodes, head/tail pointers, next references

Compare with arrays/ArrayList (continuous vs linked memory)

See why some ops are O(1) and others O(n)

Practice real-world use cases: To-Do lists, checkout lines, queues

UI integration: connecting a data structure to a user interface

🔮 Future Enhancements

✅ Animations for adding/removing nodes

✅ Unit tests with JUnit

✅ Convert to Maven project

✅ JavaFX UI (modern look)

⬜ Save/load tasks to file

⬜ More complex data (priority queue, doubly linked list)

🙌 Credits

Built as a practice project to learn Linked Lists in Java and make it fun by connecting to real life scenarios (To-Do lists and grocery checkout lines).


---
