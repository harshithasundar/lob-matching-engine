# 📈 Algorithmic Limit Order Book (LOB) Matching Engine

<div align="center">

**A Java-based electronic trading engine implementing Price-Time Priority matching using custom data structures.**

![Java](https://img.shields.io/badge/Java-21-orange)
![DSA](https://img.shields.io/badge/Data%20Structures-Custom-blue)
![Algorithm](https://img.shields.io/badge/Algorithm-Price--Time%20Priority-green)
![Status](https://img.shields.io/badge/Status-v1.0%20Complete-brightgreen)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

</div>

---

## 📖 Overview

This project is a simplified implementation of an electronic **Limit Order Book (LOB)** similar to those used by stock exchanges.

The engine accepts BUY and SELL limit orders, matches them using **price-time priority**, executes trades, maintains the order book, records trade history, and generates market statistics.

The primary objective of this project was to build the complete matching logic **from scratch**, focusing on algorithms and data structures instead of relying on Java collection classes for queue management.

---

# ✨ Features

* ✅ Price-Time Priority Matching
* ✅ FIFO Order Execution
* ✅ Partial Order Fills
* ✅ Full Order Fills
* ✅ Continuous Order Matching
* ✅ Order Cancellation (O(1))
* ✅ Trade History Recording
* ✅ CSV Order Replay
* ✅ Market Metrics
* ✅ Final Order Book Snapshot

---

# 🏗️ System Architecture

```text
                 CSV Orders
                      │
                      ▼
              CSVOrderReader
                      │
                      ▼
              Matching Engine
                      │
         ┌────────────┴────────────┐
         ▼                         ▼
     Order Book              Trade History
         │
         ▼
     Price Levels
         │
         ▼
 Custom Doubly Linked List
```

---

# 🧠 Matching Algorithm

Incoming orders are processed using **Price-Time Priority**.

1. Compare the incoming order with the best available opposite-side price.
2. Execute trades while prices are compatible.
3. Handle partial fills automatically.
4. Remove fully executed orders.
5. Insert any remaining quantity into the order book.

This ensures fair execution identical to real-world exchange matching engines.

---

# 🗂️ Project Structure

```text
lob-matching-engine/
│
├── data/
│   └── sample_orders.csv
│
├── screenshots/
│   ├── project-output.png
│   ├── project-structure.png
│   ├── matching-engine.png
│   └── trade-history.png
│
├── src/
│
│   └── com/
│       └── harshitha/
│           └── lob/
│
│               ├── book/
│               ├── datastructures/
│               ├── engine/
│               ├── io/
│               ├── metrics/
│               └── model/
│
└── README.md
```

---

# ⚙️ Technologies Used

* Java
* TreeMap
* HashMap
* Custom Doubly Linked List
* Object-Oriented Programming
* CSV File Processing
* Git & GitHub

---

# 📚 Core Data Structures

| Data Structure            | Purpose                                          |
| ------------------------- | ------------------------------------------------ |
| TreeMap                   | Stores BUY and SELL price levels in sorted order |
| HashMap                   | O(1) active order lookup                         |
| Custom Doubly Linked List | FIFO order queue within each price level         |
| Node                      | Constant-time insertion and removal              |

---

# 📊 Time Complexity

| Operation          |                  Complexity |
| ------------------ | --------------------------: |
| Add Order          |                    O(log n) |
| Best Bid / Ask     |                        O(1) |
| Order Cancellation |                        O(1) |
| Order Matching     | O(k) *(k = matched orders)* |
| Trade Recording    |                        O(1) |

---

# 📸 Screenshots

## Console Output

![Project Output](screenshots/project-output.png)

---

## Project Structure

![Project Structure](screenshots/project-structure.png)

---

## Matching Engine

![Matching Engine](screenshots/matching-engine.png)

---

## Trade History

![Trade History](screenshots/trade-history.png)

---

# ▶️ Sample Output

```text
========== TRADE HISTORY ==========
TRADE | BUY:1 SELL:3 PRICE:500.00 QTY:60
TRADE | BUY:4 SELL:2 PRICE:501.00 QTY:40
TRADE | BUY:4 SELL:5 PRICE:502.00 QTY:30
TRADE | BUY:4 SELL:7 PRICE:500.00 QTY:10
TRADE | BUY:6 SELL:7 PRICE:500.00 QTY:20
TRADE | BUY:1 SELL:7 PRICE:500.00 QTY:10
===================================

========== MARKET SUMMARY ==========
Orders Processed : 8
Trades Executed  : 6
Volume Traded    : 170
====================================

========== ORDER BOOK ==========

BUY:
503.0 -> 50
500.0 -> 30

SELL:

===============================
```

---

# 🚀 How to Run

Clone the repository.

Compile all Java files:

```powershell
javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

Run the application:

```powershell
java -cp out com.harshitha.lob.Main
```

---

# 🎯 Learning Outcomes

During this project I gained practical experience with:

* Order matching algorithms
* Price-Time Priority execution
* Designing custom data structures
* Java object-oriented design
* Time complexity analysis
* Financial market fundamentals
* Modular software architecture
* Git version control

---

# 🔮 Future Enhancements

* Spring Boot REST API
* React Dashboard
* Live Order Book Visualization
* WebSocket-based real-time updates
* Multi-symbol trading support
* Performance benchmarking
* Docker deployment

---

# 👩‍💻 Author

**Harshitha Sundar**

Computer Science Engineering Student

Building backend systems, algorithmic software, and scalable Java applications.

If you found this project interesting, consider giving it a ⭐ on GitHub.
