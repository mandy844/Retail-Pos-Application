# Retail POS Management System

Java Swing desktop POS application using JDBC, PostgreSQL and the DAO design pattern.

## Project source
Download `Retail_POS_Application_Source.zip` from the repository to get the complete Maven project, Java source packages, SQL schema and ERD notes.

## Database
The PostgreSQL setup script is `database/schema.sql` inside the ZIP. Run it using pgAdmin or psql. Configure `POS_DB_URL`, `POS_DB_USER` and `POS_DB_PASSWORD` before running the application.

## Run
Requires JDK 17+, Maven and PostgreSQL. From the extracted project folder run `mvn clean package`, then `mvn exec:java -Dexec.mainClass=\"ke.ac.jkuat.pos.Main\"`.

See the supplied project report for objectives, architecture, database design and testing plan.