# Retail Point of Sale (POS) Management System
## Project Report

**Course unit:** [Insert course unit]  
**Student name(s):** [Insert name(s)]  
**Registration number(s):** [Insert registration number(s)]  
**Lecturer:** [Insert lecturer]  
**Institution:** Jomo Kenyatta University of Agriculture and Technology  
**Date:** December 2026

## 1. Introduction
The Retail POS Management System is a Java desktop application intended to computerize basic retail shop operations. It provides product maintenance, checkout, payment recording, stock updates and sales history. Java Swing provides the graphical interface, JDBC provides database connectivity, PostgreSQL stores application data, and the DAO pattern separates database operations from the interface.

## 2. Problem Statement
Manual sales recording and stock calculations can lead to arithmetic errors, incomplete transaction records and inaccurate inventory balances. Retrieving previous sales may also be difficult. The system provides a central database-backed application to improve the consistency and retrieval of retail sales records.

## 3. Objectives
- Register, view, update, delete and search products.
- Display product prices and available stock.
- Add products and quantities to a checkout cart.
- Calculate line subtotals and the total payable.
- Record cash, card or mobile-money payments.
- Deduct sold quantities from inventory.
- View sales transaction history.
- Apply the DAO pattern and JDBC for database access.

## 4. Scope and Requirements
The system covers product management, product search, cart-based sales processing, payment recording, stock control and sales history. It is designed as a single desktop application connected to a PostgreSQL database.

## 5. Architecture and Design
The application uses a layered design:
- **View layer:** Java Swing screens for products, point of sale and sales history.
- **Service layer:** checkout validation, total calculation and transaction coordination.
- **DAO layer:** interfaces defining product and sales data operations.
- **DAO implementation layer:** JDBC code using PreparedStatement and ResultSet.
- **Database layer:** PostgreSQL tables and relationships.

The separation means the Swing interface does not directly execute SQL statements.

## 6. Database Design
The database is named `retail_pos` and contains five tables:
1. **categories:** category_id (PK), category_name.
2. **products:** product_id (PK), product_name, description, category_id (FK), price, quantity, created_at, updated_at.
3. **sales:** sale_id (PK), sale_date, total_amount.
4. **sale_items:** sale_item_id (PK), sale_id (FK), product_id (FK), quantity, unit_price, subtotal.
5. **payments:** payment_id (PK), sale_id (unique FK), payment_method, amount_paid, payment_date, reference_number.

A category can have multiple products. A sale can have multiple sale item rows. Each sale item refers to one product. A sale has one payment record in this implementation. The unit price is stored on each sale item so historical sales are not affected by later product price changes.

The complete SQL schema is in `database/schema.sql`; the relationships are described in `database/ERD.md`.

## 7. JDBC and DAO Implementation
`DatabaseConnection` creates connections through JDBC DriverManager. `ProductDAO` and `SalesDAO` define data access contracts. `ProductDAOImpl` implements product CRUD and search. `SalesDAOImpl` creates sales, inserts sale items, reduces stock and records payments. Parameterized `PreparedStatement` queries are used for data operations and `ResultSet` retrieves query results.

## 8. Sales Transaction Processing
The checkout service calculates the total and starts a database transaction by disabling auto-commit. It inserts the sale, deducts stock, inserts sale item records and records the payment. The service commits only when all operations succeed. If an operation fails, it rolls back the transaction, preventing partial sale records or incomplete stock deductions.

## 9. User Interface
The application provides three main tabs:
- **Products:** add, update, delete, search and refresh product records.
- **Point of Sale:** add products to a cart, specify quantities, calculate the total and complete payment.
- **Sales History:** display recorded sale IDs, dates, totals and payment methods.

## 10. Testing Plan
| Test | Expected result | Status |
|---|---|---|
| Add product with valid details | Product is stored and listed | To be tested |
| Search by product name or ID | Matching products are displayed | To be tested |
| Enter negative price or quantity | Validation/database constraint rejects it | To be tested |
| Checkout with sufficient stock | Sale, items and payment are stored; stock decreases | To be tested |
| Checkout with insufficient stock | Checkout fails and transaction rolls back | To be tested |
| Open sales history | Stored transactions are displayed | To be tested |

**Do not mark tests as passed until you run them against your own PostgreSQL instance.**

## 11. Installation and Execution
1. Install JDK 17 or newer, Maven and PostgreSQL.
2. Run `database/schema.sql` using psql while connected to the PostgreSQL maintenance database. The script creates and connects to `retail_pos`.
3. Configure `POS_DB_URL`, `POS_DB_USER` and `POS_DB_PASSWORD` environment variables. Defaults in the code are localhost:5432, database retail_pos, user postgres and password postgres.
4. Open the folder as a Maven project in an IDE and allow Maven to download the PostgreSQL JDBC driver.
5. Run `ke.ac.jkuat.pos.Main`, or use `mvn clean package` followed by `mvn exec:java -Dexec.mainClass="ke.ac.jkuat.pos.Main"`.

## 12. Limitations and Future Improvements
The prototype does not currently include cashier authentication, role-based access, receipt printing, tax configuration, returns, supplier management, split payments or automated integration tests. These can be added in future versions.

## 13. Conclusion
The project demonstrates the use of Java Swing, JDBC, PostgreSQL and the DAO design pattern in a retail sales application. It provides product management, checkout, payment recording, inventory updates and sales history, with transaction handling to protect database consistency.

## Appendix
Add screenshots of the running application, database tables and test results before final submission. Replace all student and course placeholders with the correct details.
