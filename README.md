# Order Processing System

## Overview

The Order Processing System is a simple Low-Level Design (LLD) project implemented in Java that simulates the lifecycle of customer orders. The application allows users to create, search, cancel, and view orders through a console-based menu.

A background scheduler automatically processes pending orders, demonstrating concurrency handling and thread-safe design.

---

## Features

* Create new orders with multiple items
* Search orders by Order ID
* View all orders
* Filter orders by status
* Cancel pending orders
* Automatic order processing using a scheduler
* Thread-safe order status updates
* In-memory data storage

---

### OrderItem

Represents an individual item within an order.

**Attributes**

* product
* quantity
* price

An order can contain one or more `OrderItem` objects.

---

### OrderProcessingSystemMenu

Console-based user interface.

**Supported Operations**

1. Create Order
2. Search Order by ID
3. Cancel Order
4. View All Orders
5. Search Orders by Status
6. Exit

**Order Creation Flow**

* Enter customer name
* Add one or more products
* Specify quantity and price for each product
* Continue adding items until the user chooses to stop
* Create the order with all entered items

---

## Sample Usage

```text
_______ Order Processing System _______

1. Create Order
2. Search Order by ID
3. Cancel Order
4. View All Orders
5. Search Orders by Status
6. Exit
```

Create an order:

```text
Enter Customer Name: John

Enter Product: Laptop
Enter Quantity: 1
Enter Price: 50000
Add more items (1-YES / 0-No)
1

Enter Product: Mouse
Enter Quantity: 2
Enter Price: 500
Add more items (1-YES / 0-No)
0
```

Output:

```text
Order created with Id:
7f1c2a7e-xxxx-xxxx-xxxx-xxxxxxxxxxxx
```

---

## Assumptions

* Data is stored only in memory.
* No database persistence.
* Single JVM execution.
* Scheduler only moves orders from `PENDING` to `PROCESSING`.
* An order can contain multiple items.
* Item details are collected interactively during order creation.

---

## Future Enhancements

* Database integration (MySQL/PostgreSQL)
* Order total calculation
* Inventory management
* Payment processing
* Complete status workflow automation
* REST API using Spring Boot
* Logging framework integration
* Unit and integration tests
* Order update functionality
* User authentication and authorization
