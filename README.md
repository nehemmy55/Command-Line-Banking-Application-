
---

# Command-Line Banking Application

**Project Date:** Thursday, 18 September 2025
**Subject:** Advanced Object-Oriented Programming (OOP) Project

## Table of Contents

1. [Project Overview](#project-overview)
2. [Objective](#objective)
3. [Features](#features)
4. [Technologies Used](#technologies-used)
5. [Project Structure](#project-structure)
6. [Usage](#usage)
7. [Learning Outcomes](#learning-outcomes)

---

## Project Overview

This project is a **command-line banking application** built in Java. It simulates a real-world banking system by allowing the management of customers, multiple account types, transactions, and custom exception handling. The project emphasizes advanced OOP concepts like **composition**, **polymorphism**, and **custom exception handling**, along with Java's **Date/Time API** for transaction tracking.

---

## Objective

The main objective of this project is to design and implement a multi-class banking system that:

* Manages **customers** and **different types of accounts**
* Handles **deposits and withdrawals**
* Tracks **transactions**
* Implements **custom exception handling** for invalid operations
* Provides a **printable account statement** for users

---

## Features

1. **Customer Management:**

   * Store customer details: `customerId`, `name`, and `emailAddress`.

2. **Account Types:**

   * Abstract `Account` class with `SavingsAccount` and `CheckingAccount` subclasses.
   * `SavingsAccount` supports interest rates.
   * `CheckingAccount` supports overdraft limits.

3. **Transactions:**

   * Track deposits and withdrawals using `Transaction` class.
   * Timestamp each transaction using `LocalDateTime`.

4. **Custom Exception Handling:**

   * `InsufficientFundsException` for invalid withdrawals.
   * Graceful error handling during transactions.

5. **Account Statement:**

   * Print a formatted statement of all account transactions.

6. **Bank Controller:**

   * `Bank` class manages all customers and accounts using `Map<String, Account>`.
   * Methods include `openAccount`, `getAccount`, and `executeWithdrawal`.

---

## Technologies Used

* **Java SE**
* **Object-Oriented Programming (OOP)**
* **Java Collections Framework** (`Map`, `List`)
* **Java Date/Time API** (`LocalDateTime`)
* **Custom Exceptions**

---

## Project Structure

```
src/
├── Customer.java
├── Account.java
├── SavingsAccount.java
├── CheckingAccount.java
├── Transaction.java
├── InsufficientFundsException.java
└── Bank.java
```

**Class Responsibilities:**

* **Customer:** Stores customer details
* **Account (abstract):** Defines deposit, withdraw, and transaction tracking
* **SavingsAccount & CheckingAccount:** Implement specific account logic
* **Transaction:** Stores timestamp, type, and amount
* **InsufficientFundsException:** Handles withdrawal errors
* **Bank:** Manages accounts and transactions

---

## Usage

1. Compile the project:

   ```bash
   javac *.java
   ```
2. Run the main banking application class:

   ```bash
   java Bank
   ```
3. Use the command-line interface to:

   * Open new accounts
   * Deposit or withdraw funds
   * Print account statements

**Note:** Withdrawal attempts exceeding the balance (or overdraft limit) will throw a friendly error message.

---

## Learning Outcomes

By completing this project, you will learn:

* How to **model real-world entities** using Java classes and composition
* Implementation of **abstract classes and polymorphism**
* **Custom exception handling** for business rules
* Managing **collections** with `Map` and `List`
* Using **Java Date/Time API** to track transactions
* Building a **functional command-line application**

---


