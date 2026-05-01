# 🎟️ Multi-Threaded Online Ticket Booking System

## 📌 Project Overview

This project is a **Java application** that simulates an online ticket booking system where multiple users attempt to book tickets concurrently.

The system demonstrates how **multithreading and synchronization** work together to prevent **race conditions** and **overbooking**.

---

## 🚀 Key Features

* 👥 Simulates multiple users using **threads**
* 🔒 Uses **synchronization** to ensure safe booking
* ⚠ Handles errors using **custom exceptions**
* 📦 Uses **Java Collections (ArrayList, HashMap)** to manage data
* 🎯 Ensures that tickets are never overbooked

---

## 🛠️ Technologies Used

* Core Java
* Multithreading
* Collections Framework
* Exception Handling

---

## 📁 Project Structure

```
TicketBookingSystem/
│
├── src/
│   ├── main/java/
│   ├──── com.ticketbooking/
│   │     └── TicketBookingApp.java
│   ├──── com.ticketbooking.exception/
│   │     └── BookingNotFoundException.java
│   │     └── InsufficientTicketsException.java
│   │     └── InvalidTicketIdException.java
│   │     └── InvalidUserInputException.java
│   ├──── com.ticketbooking.model/
│   │     └── Booking.java
│   │     └── Event.java
│   │     └── User.java
│   ├──── com.ticketbooking.service/
│   │     └── BookingService.java
│   │     └── ConcurrentBookingSimulator.java
│   ├──── com.ticketbooking.util/
│   │     └── ConsoleDisplay.java
│   │     └── DataSeeder.java
│   │     └── IdGenerator.java 
│   ├── webapp/
│       └── index.html
│
└── README.md
```

---

## 🔄 How the System Works

1. The system initializes a set of tickets (for an event)
2. Multiple threads (users) are created
3. Each thread tries to book tickets at the same time
4. A **synchronized method** ensures:

   * Only one thread updates ticket data at a time
5. If tickets are available → booking succeeds ✅
6. If tickets are not available → exception is thrown ❌

---

## 🧠 Core Concepts Demonstrated

### 🔹 Multithreading

Multiple users are simulated using threads running simultaneously.

### 🔹 Synchronization

Prevents multiple threads from modifying ticket data at the same time.

### 🔹 Race Condition Prevention

Ensures that two users cannot book the same ticket simultaneously.

### 🔹 Exception Handling

Handles cases like:

* Insufficient tickets
* Invalid input

---

## ▶️ How to Run the Project (Eclipse)

1. Open Eclipse
2. Create a **Dynamic Web Project**
3. Create packages as per the above file structure
4. Add all Java files and HTML File
5. Run `index.html`
   
---

## 🎯 Learning Outcome

This project helps understand:

* Real-time concurrency problems
* Thread safety using synchronization
* How Java handles shared resources
* Importance of locking mechanisms

---

## 👩‍💻 Author

* Charitha Sri

---

## ⭐ Final Note

Even if hundreds of users try to book tickets at the same time,
👉 **only available tickets will be booked — no overbooking happens.**

---
