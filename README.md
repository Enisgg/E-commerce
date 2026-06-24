# Java E-Commerce Store

A desktop e-commerce application developed in Java using Swing. The application simulates an online shopping experience, allowing users to browse products, add items to a shopping cart, manage quantities, and generate invoices after checkout.

---

## Overview

This project was developed to demonstrate object-oriented programming principles, graphical user interface development, event-driven programming, and file handling in Java.

The application provides a complete shopping workflow, from product selection to checkout and invoice generation, through a desktop-based graphical interface.

---

## Features

### Product Catalog

Products are organized into categories:

* Phones
* Cars
* Clothing

Each product contains:

* Product name
* Price
* Product image reference

---

### Shopping Cart

Users can:

* Browse available products
* Add products to the cart
* Select desired quantities
* View cart contents

The system automatically calculates item totals and overall purchase costs.

---

### Cart Management

* Update product quantities
* View product details
* Automatically recalculate totals
* Manage multiple products in a single order

---

### Checkout System

The application simulates an online purchase process by offering:

* Credit/Debit Card payment option
* PayPal payment option

---

### Invoice Generation

After checkout, the application automatically generates an invoice file containing:

* Purchased products
* Quantity of each product
* Unit prices
* Final order total

The invoice is exported as:

```text
invoice.txt
```

---

## Technologies Used

| Technology                 | Purpose                  |
| -------------------------- | ------------------------ |
| Java                       | Application development  |
| Java Swing                 | Graphical User Interface |
| Java Collections Framework | Data management          |
| HashMap                    | Product categorization   |
| ArrayList                  | Product storage          |
| File I/O                   | Invoice generation       |
| Event Handling             | User interaction         |

---

## Architecture

The project follows an object-oriented design approach.

### Main Classes

#### Product

Represents an individual product.

Properties:

* Name
* Price
* Image Path

#### Menu

Handles:

* User interface
* Product categories
* Shopping cart operations
* Checkout process
* Invoice generation

---

## Key Programming Concepts

### Object-Oriented Programming

* Classes
* Objects
* Constructors
* Encapsulation

### GUI Development

* JFrame
* JPanel
* JTable
* JList
* JButton
* JDialog
* JScrollPane

### Collections Framework

Utilizes:

```java
HashMap<String, List<Product>>
```

for category management and product organization.

### Event-Driven Programming

Implements:

* Button actions
* Mouse events
* Dialog interactions

### File Handling

Uses:

```java
BufferedWriter
FileWriter
```

to generate invoices and export purchase information.

---

## Example Workflow

1. Browse product categories
2. Select a product
3. Add product to cart
4. Choose quantity
5. Review cart contents
6. Proceed to checkout
7. Generate invoice

---

## Learning Outcomes

Through this project I gained practical experience with:

* Java desktop application development
* Java Swing GUI programming
* Object-oriented software design
* Event-driven programming
* Collections Framework
* File handling and data export
* Shopping cart and business logic implementation

---

## Future Improvements

* Database integration (MySQL or SQLite)
* User authentication system
* Product search functionality
* Product image display
* Order history tracking
* Real payment gateway integration
* Improved UI/UX design

---

## Author

**Enis G.**

Software Engineering Student


