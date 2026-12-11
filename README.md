# Retail POS Management System

Java Swing desktop Point of Sale application using JDBC, PostgreSQL and the DAO design pattern.

## Source code
The complete Maven source tree is in this repository under:
- `src/main/java/ke/ac/jkuat/pos/config`
- `src/main/java/ke/ac/jkuat/pos/model`
- `src/main/java/ke/ac/jkuat/pos/dao`
- `src/main/java/ke/ac/jkuat/pos/dao/impl`
- `src/main/java/ke/ac/jkuat/pos/service`
- `src/main/java/ke/ac/jkuat/pos/view`

## Database
The PostgreSQL schema is in `database/schema.sql`. It creates `retail_pos`, five related tables, constraints, indexes and sample category/product data. Run it with psql while connected to the PostgreSQL maintenance database. The ERD relationship notes are in `database/ERD.md`.

## Requirements
- JDK 17 or newer
- Apache Maven 3.8+
- PostgreSQL 14+

## Configure
The application reads these environment variables:
- `POS_DB_URL` (default: `jdbc:postgresql://localhost:5432/retail_pos`)
- `POS_DB_USER` (default: `postgres`)
- `POS_DB_PASSWORD` (default: `postgres`)

Change the defaults or set environment variables to match your local PostgreSQL setup. Do not commit real credentials.

## Run
From the repository root:
```bash
mvn clean package
mvn exec:java -Dexec.mainClass="ke.ac.jkuat.pos.Main"
```

## Report
See `docs/PROJECT_REPORT.md` for the project report, requirements, architecture, database design, transaction handling and test plan. Replace the student/course placeholders and add screenshots and actual test results before submission.
