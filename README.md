# ShopEase Order Management System

A console-based Java application implementing Object-Oriented Programming (OOP) principles for managing products, orders, payments, and order status transitions in memory.

## Features
- Product catalog with polymorphic pricing (`RegularProduct`, `BulkProduct`, `FragileProduct`).
- Order creation with automatic IDs (`ORD-1001`, ...), item merging, and read-only item access.
- Simulated payment methods (`CashOnDelivery`, `CardPayment`, `WalletPayment`) via `PaymentMethod`.
- Enforced order lifecycle (`PENDING` -> `PAID` -> `SHIPPED` -> `DELIVERED`, or cancellation with refund rules).
- Input and business-rule validation using `IllegalArgumentException` and `IllegalStateException`.

## Java Version
- Java 17+ (update if you compiled with a different JDK version)

## Compile and Run

From the project source root (containing the `order/` package folder):

```bash
javac -d out order/*.java
java -cp out order.Main
