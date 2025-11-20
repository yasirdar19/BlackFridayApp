# Black Friday Shopping Application

This project models a basic shopping system for Black Friday using two core design patterns: **Composite Pattern** and **Observer Pattern**.  
The goal is to build a flexible product catalog (with categories and items) and a notification system that informs subscribed customers whenever a new deal is announced.

---

## Overview

The application contains two major components:

### **1. Product Catalog**
A hierarchical structure where:
- **Products** represent individual items such as *Laptop*, *Headphones*, or *Jacket*.
- **Categories** represent groups of products like *Electronics* or *Clothing*.

All products and categories extend a single base class, allowing them to be handled uniformly.

### **2. Deal Notification System**
Customers can subscribe to receive deal alerts.  
When a new Black Friday deal is announced, all subscribed customers automatically get notified.

---

## Design Patterns Used

### 🔹 Composite Pattern
The Composite pattern is used to build the product catalog.

- **ProductComponent** is the abstract base class for:
    - `Product` (leaf)
    - `Category` (composite)

This allows the whole catalog to be displayed or extended without needing to distinguish between single items and categories.

---

### 🔹 Observer Pattern
The Observer pattern is used for notifying customers.

- **BlackFridayDeals** → Subject
- **Customer** → Observer

Subscribed customers receive notifications whenever a new deal is published.

---

## Features

✔ Hierarchical product catalog (categories + items)  
✔ Display entire catalog using recursion  
✔ Add unlimited products or nested categories  
✔ Customer subscription system  
✔ Automatic deal notifications  
✔ Clean and organized console output

---

## How to Run

1. Import the project into IntelliJ, VS Code, Eclipse, or any Java IDE.
2. Compile all `.java` files.
3. Run the **BlackFridayApp** class.
4. View:
    - Full product catalog printed in a tree-like format
    - Deal notifications sent to subscribed customers

---

## Example Output
```
Product Catalog:
Category: Black Friday Deals
Category: Electronics
Product: Laptop, Price: $799.99
Product: Smartphone, Price: $499.99
Product: Headphones, Price: $99.99
Category: Clothing
Product: Jacket, Price: $59.99
Product: Pants, Price: $39.99
Product: Caps, Price: $29.99

Notifying customers about a deal:
Dear Jayson, New deal available! Huge discounts on Electronics!
Dear Yasir, New deal available! Huge discounts on Electronics!
Dear hasan, New deal available! Huge discounts on Electronics!

Customer Ali is not subscribed to deal notifications.
```
---

## Project Structure
```

BlackFridayShoppingApp/
│
├── ProductComponent.java
├── Product.java
├── Category.java
│
├── Customer.java
├── BlackFridayDeals.java
│
└── BlackFridayApp.java
```
---

## Class Descriptions

### **ProductComponent**
Abstract class representing both products and categories.  
Defines the base operations such as:
- `getName()`
- `getPrice()`
- `add()`
- `display()`

---

### **Product**
Leaf class representing a single purchasable item.  
Stores:
- name
- price

Implements its own display formatting.

---

### **Category**
Composite class containing:
- products
- sub-categories

Uses recursion to display all items under itself.

---

### **Customer**
Represents a shopper who wants to receive deal alerts.  
Has a `receiveNotification()` method that displays the deal message.

---

### **BlackFridayDeals**
Subject class that manages:
- customer subscriptions
- broadcasting deal notifications

Calls `receiveNotification()` on all subscribed customers.

---

### **BlackFridayApp**
Main class that:
- Builds the catalog
- Displays the structure
- Registers customers
- Sends deal notifications

---

## Sources Used

- Class notes and slides
- GitHub Copilot (IntelliJ)
- https://github.com/OOD-NCF

---

## Author

**Yasir Dar**  
New College of Florida  
OOD – Homework 2, Problem 2

---

## Version

**1.0.0** – Last Updated: November 19, 2025
